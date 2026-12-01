package day_7;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class FindHowManySplits {
    public static void main(String[] args) throws FileNotFoundException {

        File inputFile = new File("day_7/input.txt");
        findHowManySplitsAndTimelines(inputFile);

    }

    private static void findHowManySplitsAndTimelines(File inputFile) throws FileNotFoundException {
        Scanner scanner = new Scanner(inputFile);
        String nextLine;

        String firstLine = scanner.nextLine();
        Long[] uniqueTimelinesTracker = new Long[firstLine.length()];
        for (int i = 0; i < uniqueTimelinesTracker.length; i++) {
            uniqueTimelinesTracker[i] = 0L;
        }
        uniqueTimelinesTracker[firstLine.indexOf('S')] = 1L;
        Long timelines = 1L;
        int splits = 0;

        while (scanner.hasNextLine()) {

            nextLine = scanner.nextLine();
            char[] lineChars = nextLine.toCharArray();

            for (int i = 0; i < lineChars.length; i++) {
                if (lineChars[i] == '^' && uniqueTimelinesTracker[i] > 0) {
                    splits++;
                    timelines += uniqueTimelinesTracker[i];
                    uniqueTimelinesTracker[i-1] += uniqueTimelinesTracker[i];
                    uniqueTimelinesTracker[i+1] += uniqueTimelinesTracker[i];
                    uniqueTimelinesTracker[i] = 0L;
                }
            }

        }

        System.out.println("Number of splits: " + splits);
        System.out.println("Number of timelines: " + timelines);

        scanner.close();

    }
}
