package day_5;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.List;
import java.util.ListIterator;
import java.util.Scanner;

public class FindFreshIngredients {
    public static void main(String[] args) throws FileNotFoundException {

        File inputFile = new File("day_5/input.txt");
        findFreshIngredients(inputFile);
        findFreshIngredientIdCount(inputFile);

    }

    private static void findFreshIngredientIdCount(File inputFile) throws FileNotFoundException {

        Scanner scanner = new Scanner(inputFile);
        String nextLine;
        String[] rangeSplit;
        ArrayList<RangePair> rangePairs = new ArrayList<>();

        while (scanner.hasNextLine()) {

            nextLine = scanner.nextLine();

            if (nextLine.contains("-")) {
                rangeSplit = nextLine.split("-");
                rangePairs.add(new RangePair(Long.parseLong(rangeSplit[0]), Long.parseLong(rangeSplit[1])));
            } else {
                break;
            }

        }

        scanner.close();

        rangePairs.sort((a, b) -> a.start.compareTo(b.start));

        ListIterator<RangePair> iter = rangePairs.listIterator();
        Long currStart = -1L;
        Long currEnd = -1L;
        Long totalFreshIds = 0L;
        RangePair nextPair;

        while (iter.hasNext()) {
            if (currStart == -1L && currEnd == -1L) {
                nextPair = iter.next();
                currStart = nextPair.start;
                currEnd = nextPair.end;
            }
            if (!iter.hasNext()) {
                totalFreshIds += currEnd - currStart + 1;
            } else {
                nextPair = iter.next();
                if (nextPair.start <= currEnd) {
                    currEnd = Math.max(currEnd, nextPair.end);
                } else {
                    totalFreshIds += currEnd - currStart + 1;
                    currStart = nextPair.start;
                    currEnd = nextPair.end;
                }
            }
        }
        totalFreshIds += (currEnd - currStart + 1);

        System.out.println("Total fresh ingredient IDs: " + totalFreshIds);

    }

    private static class RangePair {
        Long start;
        Long end;

        RangePair(Long start, Long end) {
            this.start = start;
            this.end = end;
        }
    }

    private static void findFreshIngredients(File inputFile) throws FileNotFoundException {

        Scanner scanner = new Scanner(inputFile);
        ArrayList<ArrayList<Long>> idRange = new ArrayList<>();
        String nextLine;
        Long idToCheck;
        String[] rangeSplit;

        while (scanner.hasNextLine()) {

            nextLine = scanner.nextLine();
            ArrayList<Long> rangePair = new ArrayList<>();

            if (nextLine.contains("-")) {
                rangeSplit = nextLine.split("-");
                rangePair.add(Long.parseLong(rangeSplit[0]));
                rangePair.add(Long.parseLong(rangeSplit[1]));
                idRange.add(rangePair);
            } else {
                break;
            }

        }

        int foundFresh = 0;

        while (scanner.hasNextLong()) {
            idToCheck = scanner.nextLong();

            for (List<Long> rangePair : idRange) {
                if (idToCheck >= rangePair.get(0) && idToCheck <= rangePair.get(1)) {
                    foundFresh++;
                    break;
                }
            }

        }

        scanner.close();

        System.out.println("Found fresh: " + foundFresh);

    }
}
