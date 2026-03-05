package com.example;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;
import java.util.regex.Pattern;

public class WordsChecker {
    private static final Set<Character> NORMALIZED_RUSSIAN_ALPHABET = new HashSet<>(
            Arrays.asList('а','б','в','г','д','е','ж','з','и','й','к','л','м','н','о',
                    'п','р','с','т','у','ф','х','ц','ч','ш','щ','ъ','ы','ь','э','ю','я')
    );

    private static final Pattern CYRILLIC_5_RE = Pattern.compile("^[а-я]{5}$");

    public static String normalizeWord(String word) {
        return word.trim()
                .toLowerCase()
                .replace("ё","е")
                .replace("-","")
                .replace(" ","");
    }

    public static boolean isValidFiveLetterWord(String word) {

        if (word == null || word.isEmpty())
            return false;

        String normalizedWord = normalizeWord(word);

        if (!CYRILLIC_5_RE.matcher(normalizedWord).matches())
            return false;

        for (char c : normalizedWord.toCharArray()) {
            if (!NORMALIZED_RUSSIAN_ALPHABET.contains(c))
                return false;
        }

        return true;
    }
}
