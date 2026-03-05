package com.example;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class GuessEvaluator {

    public static String bestGuess(List<String> possibleWords) {

        if (possibleWords.size() <= 2)
            return possibleWords.get(0);

        int limit = Math.min(50, possibleWords.size());

        List<String> candidates = possibleWords.subList(0, limit);

        String bestWord = candidates.get(0);
        int bestScore = Integer.MAX_VALUE;

        for (String candidate : candidates) {

            int score = evaluate(candidate, possibleWords);

            if (score < bestScore) {
                bestScore = score;
                bestWord = candidate;
            }
        }

        return bestWord;
    }

    private static int evaluate(String word, List<String> possibleWords) {

        Map<String,Integer> patterns = new HashMap<>();

        for (String target : possibleWords) {

            int[] feedback = new int[5];

            char[] t = target.toCharArray();
            char[] w = word.toCharArray();

            boolean[] usedT = new boolean[5];
            boolean[] usedW = new boolean[5];

            for (int i = 0; i < 5; i++) {

                if (w[i] == t[i]) {
                    feedback[i] = 2;
                    usedT[i] = true;
                    usedW[i] = true;
                }
            }

            for (int i = 0; i < 5; i++) {

                if (usedW[i])
                    continue;

                for (int j = 0; j < 5; j++) {

                    if (!usedT[j] && w[i] == t[j]) {

                        feedback[i] = 1;
                        usedT[j] = true;
                        break;
                    }
                }
            }

            String pattern = Arrays.toString(feedback);

            patterns.put(pattern, patterns.getOrDefault(pattern,0)+1);
        }

        int max = 0;

        for (int v : patterns.values())
            if (v > max) max = v;

        return max;
    }
}
