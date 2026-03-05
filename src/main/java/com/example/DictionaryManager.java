package com.example;

import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.*;
import java.util.*;

public class DictionaryManager {

    private final Path dictionaryPath;

    private final Set<String> words = new TreeSet<>();

    public DictionaryManager(Path dictionaryPath) {
        this.dictionaryPath = dictionaryPath;
        loadWordsFromFile();
    }

    private void loadWordsFromFile() {
        if (!Files.exists(dictionaryPath)) {
            return;
        }

        try {
            for (String line : Files.readAllLines(dictionaryPath, StandardCharsets.UTF_8)) {
                String w = WordsChecker.normalizeWord(line);
                if (WordsChecker.isValidFiveLetterWord(w)) {
                    words.add(w);
                }
            }
        } catch (IOException e) {
            System.err.println("Ошибка чтения словаря: " + e.getMessage());
        }
    }

    public boolean addWord(String word) {
        String w = WordsChecker.normalizeWord(word);

        if (!WordsChecker.isValidFiveLetterWord(w)) {
            return false;
        }

        if (!words.add(w)) {
            return true;
        }

        return save();
    }

    public boolean removeWord(String word) {
        String w = WordsChecker.normalizeWord(word);

        if (!words.remove(w)) {
            return false;
        }

        return save();
    }

    public List<String> getWords() {
        return List.copyOf(words);
    }

    public boolean save() {
        try {
            Files.createDirectories(dictionaryPath.getParent());
            Path tmp = dictionaryPath.resolveSibling(dictionaryPath.getFileName() + ".tmp");

            try (BufferedWriter writer = Files.newBufferedWriter(tmp, StandardCharsets.UTF_8)) {
                for (String w : words) {
                    writer.write(w);
                    writer.newLine();
                }
            }

            Files.move(tmp, dictionaryPath,
                    StandardCopyOption.REPLACE_EXISTING,
                    StandardCopyOption.ATOMIC_MOVE);

            return true;
        } catch (IOException e) {
            System.err.println("Ошибка записи словаря: " + e.getMessage());
            return false;
        }
    }
}