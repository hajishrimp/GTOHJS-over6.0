"""Publish the prepared GTOHJS package to GitLab using a CI job token."""

import json
import os
from pathlib import Path
from urllib.error import HTTPError, URLError
from urllib.parse import quote
from urllib.request import Request, urlopen

from prepare_release import release_details


def gitlab_request(method, url, data=None, content_type=None, *, allow_missing=False):
    request = Request(url, data=data, method=method)
    request.add_unredirected_header("JOB-TOKEN", os.environ["CI_JOB_TOKEN"])
    if content_type:
        request.add_header("Content-Type", content_type)
    try:
        with urlopen(request, timeout=120) as response:
            return response.read()
    except HTTPError as error:
        if allow_missing and error.code == 404:
            return None
        raise SystemExit(f"GitLab {method} failed with HTTP {error.code}: {url}") from None
    except URLError as error:
        raise SystemExit(f"GitLab {method} failed: {error.reason}") from None


def main():
    output = Path("release-output")
    version, _ = release_details((output / "version.txt").read_text(encoding="utf-8").strip())
    commit = os.environ["CI_COMMIT_SHA"]
    project_api = f'{os.environ["CI_API_V4_URL"]}/projects/{os.environ["CI_PROJECT_ID"]}'
    version_path = quote(version, safe="")
    filename = f"gtohjs-{version}.zip"
    package_api = f"{project_api}/packages/generic/gtohjs/{version_path}/{commit}/{quote(filename, safe='')}"
    releases_api = f"{project_api}/releases"

    tag = gitlab_request("GET", f"{project_api}/repository/tags/{version_path}", allow_missing=True)
    if tag is not None and json.loads(tag)["commit"]["id"] != commit:
        raise SystemExit(f"Tag {version} already points to a different commit")

    existing_release = gitlab_request("GET", f"{releases_api}/{version_path}", allow_missing=True)
    if existing_release is not None:
        release = json.loads(existing_release)
        if release["commit"]["id"] != commit or not any(
            link["url"] == package_api for link in release["assets"]["links"]
        ):
            raise SystemExit(f"Release {version} already exists with a different commit or package")

    # Keep the upload at the same address across retries for this source commit.
    if gitlab_request("GET", package_api, allow_missing=True) is None:
        gitlab_request("PUT", package_api, (output / filename).read_bytes(), "application/zip")
    if existing_release is not None:
        print(f"GitLab Release {version} already points to the package for {commit}")
        return

    body = {
        "name": version,
        "tag_name": version,
        "ref": commit,
        "description": (output / "release-notes.md").read_text(encoding="utf-8"),
        "assets": {
            "links": [{
                "name": filename,
                "url": package_api,
                "direct_asset_path": "/gtohjs.zip",
                "link_type": "package",
            }]
        },
    }
    release = json.loads(gitlab_request("POST", releases_api, json.dumps(body).encode(), "application/json"))
    if release["commit"]["id"] != commit:
        raise SystemExit(f"GitLab Release {version} points to an unexpected commit")
    print(f"Published GitLab Release {version} from {commit}")


if __name__ == "__main__":
    main()
