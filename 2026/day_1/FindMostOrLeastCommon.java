package day_1;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.HashMap;
import java.util.Comparator;
import java.util.Map;
import java.util.Scanner;

public class FindMostOrLeastCommon {

    public static void main(String[] args) throws FileNotFoundException {
    
        File inputFile = new File("2026/day_1/input2.txt");
        findMostOrLeastCommon(inputFile, false);

    }

    private static void findMostOrLeastCommon(File inputFile, boolean findMost) throws FileNotFoundException {
    
        Scanner scanner = new Scanner(inputFile);

        HashMap<Integer, Integer> numMap = new HashMap<Integer, Integer>();

        while ( scanner.hasNextLine() ) {

            String line = scanner.nextLine();
            int x = Integer.parseInt(line.trim());

            numMap.merge(x, 1, Integer::sum);

        }

        scanner.close();

        var sortedEntries = numMap.entrySet().stream()
            .sorted(Map.Entry.comparingByValue(Comparator.reverseOrder()))
            .toList();


        if (findMost) {
            System.out.println("Three most common: " + sortedEntries.get(0).getKey() + "," + sortedEntries.get(1).getKey() + "," + sortedEntries.get(2).getKey());
            System.out.println("Multiplied together: " + sortedEntries.get(0).getKey() * sortedEntries.get(1).getKey() * sortedEntries.get(2).getKey());
        } else {
            System.out.println("Three least common: " + sortedEntries.get(sortedEntries.size() - 1).getKey() + "," + sortedEntries.get(sortedEntries.size() - 2).getKey() + "," + sortedEntries.get(sortedEntries.size() - 3).getKey());
            System.out.println("Multiplied together: " + sortedEntries.get(sortedEntries.size() - 1).getKey() * sortedEntries.get(sortedEntries.size() - 2).getKey() * sortedEntries.get(sortedEntries.size() - 3).getKey());
        }

    }

}
