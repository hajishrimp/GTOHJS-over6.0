package com.gtohjs.compat.ftbquests;

import java.io.IOException;
import java.io.UncheckedIOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Comparator;

/** Isolated-directory checks for the clean chapter installation contract. */
public final class FTBQuestsChapterInstallerChecks {
    private static int checks;

    public static void main(String[] args) throws Exception {
        Path root = Files.createTempDirectory("gtohjs-ftb-quests-check-");
        try {
            Path chapters = root.resolve("config/ftbquests/quests/chapters");
            Path chapter = chapters.resolve(FTBQuestsChapterInstaller.CHAPTER_FILE_NAME);
            String cleanTemplate = "clean chapter template\n";

            require(FTBQuestsChapterInstaller.installChapter(
                    chapters, chapter, cleanTemplate));
            require(Files.isDirectory(chapters));
            require(Files.isRegularFile(chapter));
            require(cleanTemplate.equals(Files.readString(chapter, StandardCharsets.UTF_8)));
            try (var files = Files.list(chapters)) {
                require(files.noneMatch(path ->
                        path.getFileName().toString().startsWith(".gtohjs-chapter-")));
            }

            String existingChapter = "existing chapter and player-managed data\n";
            Files.writeString(chapter, existingChapter, StandardCharsets.UTF_8);
            require(!FTBQuestsChapterInstaller.installChapter(
                    chapters, chapter, "replacement\n"));
            require(existingChapter.equals(Files.readString(chapter, StandardCharsets.UTF_8)));

            System.out.println(
                    "FTB Quests chapter installer checks passed: " + checks);
        } finally {
            deleteTree(root);
        }
    }

    private static void deleteTree(Path root) throws IOException {
        if (!Files.exists(root)) {
            return;
        }
        try (var paths = Files.walk(root)) {
            paths.sorted(Comparator.reverseOrder()).forEach(path -> {
                try {
                    Files.deleteIfExists(path);
                } catch (IOException exception) {
                    throw new UncheckedIOException(exception);
                }
            });
        } catch (UncheckedIOException exception) {
            throw exception.getCause();
        }
    }

    private static void require(boolean condition) {
        checks++;
        if (!condition) {
            throw new AssertionError("FTB Quests chapter installer check " + checks);
        }
    }
}
