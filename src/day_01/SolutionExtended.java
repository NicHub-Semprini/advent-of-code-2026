package day_01;

import template.AbstractSolution;

import java.io.BufferedReader;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class SolutionExtended extends AbstractSolution {

    public static void main(String... args) {

        // Inputs
        Map<Integer, Integer> idsMap = new HashMap<>();

        // Read input file
        String input = getFilePath("input.txt", SolutionExtended.class);
        try (BufferedReader bf = new BufferedReader(new InputStreamReader(new FileInputStream(input)))) {
            List<String> lines = bf.lines().toList();
            lines.stream().map(Integer::parseInt).forEach(id -> {
                int count = idsMap.getOrDefault(id, 0);
                idsMap.put(id, count + 1);
            });
        } catch (IOException e) {
            e.printStackTrace();
        }

        // Solution
        long result = 0;

        List<Map.Entry<Integer, Integer>> entriesList = new ArrayList<>(idsMap.entrySet());
        entriesList.sort((o1, o2) -> {
            if (o1.getValue() < o2.getValue()) {
                return -1;
            }

            if (o1.getValue() > o2.getValue()) {
                return 1;
            }

            if (o1.getKey() < o2.getKey()) {
                return -1;
            }

            return 1;
        });

        result = entriesList.get(0).getKey()
                * entriesList.get(1).getKey()
                * entriesList.get(2).getKey();

        System.out.println("result = " + result);
    }
}
