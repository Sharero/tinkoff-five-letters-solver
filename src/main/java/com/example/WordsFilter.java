package com.example;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class WordsFilter {

    public static List<String> filter(List<String> words, String guess, String feedback) {

        List<String> result = new ArrayList<>();

        Map<Character,Integer> requiredCounts = new HashMap<>();

        for (int i = 0; i < 5; i++) {

            char c = guess.charAt(i);

            if (feedback.charAt(i) == '1' || feedback.charAt(i) == '2')
                requiredCounts.put(c, requiredCounts.getOrDefault(c,0)+1);
        }

        for (String word : words) {

            if (word.equals(guess))
                continue;

            boolean valid = true;

            for (int i = 0; i < 5; i++) {

                char g = guess.charAt(i);
                char w = word.charAt(i);
                char f = feedback.charAt(i);

                if (f == '2' && w != g)
                    valid = false;

                if (f == '1' && w == g)
                    valid = false;

                if (!valid)
                    break;
            }

            if (!valid)
                continue;

            for (int i = 0; i < 5; i++) {

                if (feedback.charAt(i) == '1') {

                    if (!word.contains("" + guess.charAt(i))) {
                        valid = false;
                        break;
                    }
                }
            }

            if (!valid)
                continue;

            Map<Character,Integer> counts = new HashMap<>();

            for (char c : word.toCharArray())
                counts.put(c, counts.getOrDefault(c,0)+1);

            for (int i = 0; i < 5; i++) {

                if (feedback.charAt(i) == '0') {

                    char letter = guess.charAt(i);

                    int allowed = requiredCounts.getOrDefault(letter,0);

                    if (counts.getOrDefault(letter,0) > allowed) {
                        valid = false;
                        break;
                    }
                }
            }

            if (valid)
                result.add(word);
        }

        return result;
    }
}
