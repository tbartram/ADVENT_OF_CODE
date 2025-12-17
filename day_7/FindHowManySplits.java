package day_7;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.HashSet;
import java.util.List;
import java.util.Scanner;
import java.util.stream.Collectors;

public class FindHowManySplits {
    public static void main(String[] args) throws FileNotFoundException {

        File inputFile = new File("day_7/input.txt");
        findHowManySplits(inputFile);
        findHowManyTimelines(inputFile);

    }

    private static void findHowManyTimelines(File inputFile) throws FileNotFoundException {

        Scanner scanner = new Scanner(inputFile);
        String nextLine;

        String firstLine = scanner.nextLine();
        Long[] uniqueTimelinesTracker = new Long[firstLine.length()];
        for (int i = 0; i < uniqueTimelinesTracker.length; i++) {
            uniqueTimelinesTracker[i] = 0L;
        }
        uniqueTimelinesTracker[firstLine.indexOf('S')] = 1L;
        Long timelines = 1L;

        while (scanner.hasNextLine()) {

            nextLine = scanner.nextLine();
            char[] lineChars = nextLine.toCharArray();

            for (int i = 0; i < lineChars.length; i++) {
                if (lineChars[i] == '^' && uniqueTimelinesTracker[i] > 0) {
                    timelines += uniqueTimelinesTracker[i];
                    uniqueTimelinesTracker[i-1] += uniqueTimelinesTracker[i];
                    uniqueTimelinesTracker[i+1] += uniqueTimelinesTracker[i];
                    uniqueTimelinesTracker[i] = 0L;
                }
            }

        }

        System.out.println("Number of timelines: " + timelines);

        scanner.close();

    }

    private static void findHowManySplits(File inputFile) throws FileNotFoundException {

        Scanner scanner = new Scanner(inputFile);
        String nextLine;

        HashSet<Integer> beamIndices = new HashSet<>();
        int numSplits = 0;

        while (scanner.hasNextLine()) {

            nextLine = scanner.nextLine();

            List<Character> characters = nextLine.chars().mapToObj((i) -> Character.valueOf((char) i))
                    .collect(Collectors.toList());

            if (characters.contains('S')) {
                beamIndices.add(characters.indexOf('S'));
            }

            int splitterIndex;
            for (int i = 0; i < characters.size(); i++) {
                if (characters.get(i).equals('^') && beamIndices.contains(i)) {
                    numSplits++;
                    beamIndices.remove(i);
                    splitterIndex = i;
                    if (splitterIndex > 0) {
                        if (!beamIndices.contains(splitterIndex - 1)) {
                            beamIndices.add(splitterIndex - 1);
                        }
                    }
                    if ((splitterIndex < characters.size() - 1)) {
                        if (!beamIndices.contains(splitterIndex + 1)) {
                            beamIndices.add(splitterIndex + 1);
                        }
                    }
                }
            }

        }

        System.out.println("Number of splits: " + numSplits);

        scanner.close();

    }
}
