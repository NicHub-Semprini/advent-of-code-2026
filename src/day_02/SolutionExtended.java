package day_02;

import template.AbstractSolution;

import java.io.BufferedReader;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class SolutionExtended extends AbstractSolution {

    public static void main(String... args) {

        // Inputs
        Map<Character, Integer> waypoints = Map.of('o', 1, 'y', 2, 'g', 3, 'b', 4, 'v', 5, 'r', 6);
        char[] program = new char[0];

        // Read input file
        String input = getFilePath("input.txt", SolutionExtended.class);
        try (BufferedReader bf = new BufferedReader(new InputStreamReader(new FileInputStream(input)))) {
            List<String> lines = bf.lines().toList();
            program = lines.getFirst().toCharArray();
        } catch (IOException e) {
            e.printStackTrace();
        }

        // Solution
        long result = 0;

        Map<Character, Integer> countMap = new HashMap<>(6);
        int count = 0;
        for (int i = 0; i < program.length; i++) {
            count = countMap.getOrDefault(program[i], 0);
            countMap.put(program[i], count + 1);
        }

        char last = 'r';
        char best = 'r';
        while (!countMap.isEmpty()) {
            if (!countMap.containsKey(best)) {
                int bestDiff = 0;
                for (Character w : waypoints.keySet()) {
                    if (countMap.containsKey(w)) {
                        int diff = distance(w, last, waypoints);
                        if (diff > bestDiff) {
                            best = w;
                            bestDiff = diff;
                        }
                    }
                }
            }

            result += distance(best, last, waypoints);
            result += 6L * (countMap.get(best) - 1);

            countMap.remove(best);
            last = best;
        }

        System.out.println("result = " + result);
    }

    private static int distance(char current, char last, Map<Character, Integer> waypoints) {
        int diff = waypoints.get(current) - waypoints.get(last);
        if (diff <= 0) {
            diff += 6;
        }
        return diff;
    }
}
