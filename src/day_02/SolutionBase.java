package day_02;

import template.AbstractSolution;

import java.io.BufferedReader;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.List;
import java.util.Map;

public class SolutionBase extends AbstractSolution {

    public static void main(String... args) {

        // Inputs
        Map<Character, Integer> waypoints = Map.of('r', 0, 'o', 1, 'y', 2, 'g', 3, 'b', 4, 'v', 5);
        char[] program = new char[0];

        // Read input file
        String input = getFilePath("input.txt", SolutionBase.class);
        try (BufferedReader bf = new BufferedReader(new InputStreamReader(new FileInputStream(input)))) {
            List<String> lines = bf.lines().toList();
            program = lines.getFirst().toCharArray();
        } catch (IOException e) {
            e.printStackTrace();
        }

        // Solution
        long result = 0;
        int diff = 0;
        char last = 'r';
        char current;
        for (int i = 0; i < program.length; i++) {
            current = program[i];

            if (current == last) {
                result += 6;
            } else {
                diff = waypoints.get(current) - waypoints.get(last);
                if (diff > 0) {
                    result += diff;
                } else {
                    result += 6 + diff;
                }
            }

            last = current;
        }

        System.out.println("result = " + result);
    }
}
