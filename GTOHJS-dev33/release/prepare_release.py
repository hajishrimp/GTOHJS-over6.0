"""Validate a GTOHJS version and assemble the player package used by CI."""

import argparse
import re
import shutil
import subprocess
from pathlib import Path
from tempfile import TemporaryDirectory


ROOT = Path(__file__).resolve().parents[1]
VERSION_PATTERN = re.compile(r"[A-Za-z0-9][A-Za-z0-9._+-]*")


def release_details(requested_version):
    properties = (ROOT / "gradle.properties").read_text(encoding="utf-8")
    versions = re.findall(r"^mod_version=(.*)$", properties, re.MULTILINE)
    if len(versions) != 1 or not VERSION_PATTERN.fullmatch(versions[0]):
        raise SystemExit("Expected one valid mod_version in gradle.properties")
    version = versions[0]
    if requested_version and requested_version != version:
        raise SystemExit(f"Requested version {requested_version} does not match {version}")

    changelog = (ROOT / "CHANGELOG.md").read_text(encoding="utf-8")
    headings = list(re.finditer(r"^## (\S+)(?:[ \t].*)?$", changelog, re.MULTILINE))
    if not headings or headings[0][1] != version:
        raise SystemExit(f"The newest CHANGELOG.md heading must be {version}")
    end = headings[1].start() if len(headings) > 1 else len(changelog)
    return version, changelog[headings[0].start():end].rstrip() + "\n"


def package_release(version, notes, output):
    name = f"gtohjs-{version}"
    jar = ROOT / "build" / "libs" / f"{name}.jar"
    dev_jar = ROOT / "build" / "devlibs" / jar.name
    chapters = ROOT / "chapters"
    usage = ROOT / "release" / "USAGE_zh-CN.txt"
    if not dev_jar.is_file():
        raise SystemExit("Development JAR is missing; verify the SRG reobfuscation pipeline")
    if not jar.is_file() or not any(path.is_file() for path in chapters.rglob("*")) or not usage.is_file():
        raise SystemExit("Required release JAR, chapters, or usage guide is missing")

    output = output.resolve()
    output.mkdir(parents=True, exist_ok=True)
    with TemporaryDirectory(dir=output) as temporary:
        staging = Path(temporary)
        package = staging / name
        package.mkdir()
        shutil.copy2(jar, package / jar.name)
        shutil.copytree(chapters, package / "chapters")
        shutil.copy2(usage, package / "使用方法.txt")

        archive = staging / f"{name}.zip"
        subprocess.run(["7z", "a", "-tzip", archive.name, name], cwd=staging, check=True)
        archive.replace(output / archive.name)
    (output / "release-notes.md").write_text(notes, encoding="utf-8")


def main():
    parser = argparse.ArgumentParser(description=__doc__)
    parser.add_argument("--version", default="")
    parser.add_argument("--output", type=Path, help="Package the completed build into this directory")
    args = parser.parse_args()
    version, notes = release_details(args.version)
    if args.output is None:
        print(version)
    else:
        package_release(version, notes, args.output)


if __name__ == "__main__":
    main()
