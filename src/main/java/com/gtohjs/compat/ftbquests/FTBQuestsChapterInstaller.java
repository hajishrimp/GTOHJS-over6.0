package com.gtohjs.compat.ftbquests;

import com.gtohjs.util.ModLog;
import net.minecraftforge.fml.ModList;
import net.minecraftforge.fml.loading.FMLPaths;

import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.nio.file.FileAlreadyExistsException;
import java.nio.file.Files;
import java.nio.file.Path;

public final class FTBQuestsChapterInstaller {
    static final String CHAPTER_FILE_NAME = "gto_hjs.snbt";

    private static final String FTBQUESTS_MOD_ID = "ftbquests";
    private static final String CHAPTER_RESOURCE_PATH =
            "/ftbquests/chapters/" + CHAPTER_FILE_NAME;

    private FTBQuestsChapterInstaller() {}

    public static void installBundledChapter() {
        if (!ModList.get().isLoaded(FTBQUESTS_MOD_ID)) {
            return;
        }

        Path configDirectory = FMLPaths.CONFIGDIR.get();
        Path chapterDirectory = configDirectory
                .resolve("ftbquests")
                .resolve("quests")
                .resolve("chapters");
        Path chapterFile = chapterDirectory.resolve(CHAPTER_FILE_NAME);
        if (Files.exists(chapterFile)) {
            return;
        }

        try {
            String bundledChapter = readBundledChapter();
            if (installChapter(chapterDirectory, chapterFile, bundledChapter)) {
                ModLog.info("Installed the GTO HJS FTB Quests chapter at {}", chapterFile);
            }
        } catch (IOException exception) {
            ModLog.error("Failed to install the bundled GTO HJS FTB Quests chapter", exception);
        }
    }

    private static String readBundledChapter() throws IOException {
        try (InputStream source =
                     FTBQuestsChapterInstaller.class.getResourceAsStream(CHAPTER_RESOURCE_PATH)) {
            if (source == null) {
                throw new IOException(
                        "Bundled FTB Quests chapter is missing: " + CHAPTER_RESOURCE_PATH);
            }
            return new String(source.readAllBytes(), StandardCharsets.UTF_8);
        }
    }

    static boolean installChapter(
            Path chapterDirectory,
            Path chapterFile,
            String bundledChapter) throws IOException {
        Files.createDirectories(chapterDirectory);
        Path prepared = Files.createTempFile(chapterDirectory, ".gtohjs-chapter-", ".snbt");
        try {
            Files.writeString(prepared, bundledChapter, StandardCharsets.UTF_8);
            try {
                Files.move(prepared, chapterFile);
            } catch (FileAlreadyExistsException ignored) {
                return false;
            }
        } finally {
            Files.deleteIfExists(prepared);
        }

        return true;
    }
}
