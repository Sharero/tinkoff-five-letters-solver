package com.example;

import java.nio.file.Path;
import java.util.List;

public class Main {

    public static void main(String[] args) {

        Path wordsDictionaryPath = Path.of("src", "main", "java", "com", "example", "words.txt");

        DictionaryManager dictionaryManager = new DictionaryManager(wordsDictionaryPath);

        List<String> words = dictionaryManager.getWords();

        WordleSolver solver = new WordleSolver(words);

        solver.solve();
    }
}