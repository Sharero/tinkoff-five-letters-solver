package com.example;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class WordleSolver {

    private List<String> allWords;

    public WordleSolver(List<String> words) {
        this.allWords = words;
    }

    public void solve() {
        solve("опера");
    }

    public void solve(String firstGuess) {

        List<String> possible = new ArrayList<>(allWords);

        Scanner sc = new Scanner(System.in);

        for (int attempt = 1; attempt <= 6; attempt++) {

            if (possible.isEmpty()) {
                System.out.println("Нет возможных слов.");
                return;
            }

            if (possible.size() == 1) {
                System.out.println("Ответ: " + possible.get(0));
                return;
            }

            String guess;

            if (attempt == 1 && allWords.contains(firstGuess))
                guess = firstGuess;
            else
                guess = GuessEvaluator.bestGuess(possible);

            System.out.println("\nПопытка " + attempt + ": " + guess.toUpperCase());

            System.out.print("Введите результат (012): ");
            String feedback = sc.nextLine();

            if (feedback.equals("22222")) {
                System.out.println("Угадал!");
                return;
            }

            possible = WordsFilter.filter(possible, guess, feedback);

            System.out.println("Осталось слов: " + possible.size());
        }
    }
}
