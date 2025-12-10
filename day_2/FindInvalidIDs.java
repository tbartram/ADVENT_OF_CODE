package day_2;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.HashSet;
import java.util.Scanner;
import java.util.Set;

public class FindInvalidIDs {

    public static void main(String[] args) throws FileNotFoundException {

        File inputFile = new File("day_2/input.txt");
        findInvalidIDs(inputFile, false);

    }

    private static void findInvalidIDs(File inputFile, Boolean onlyTwice) throws FileNotFoundException {

        Scanner scanner = new Scanner(inputFile);

        Long firstID;
        Long secondID;
        Long invalidIDSum = 0L;

        scanner.useDelimiter("-");

        while (scanner.hasNextLong()) {

            firstID = scanner.nextLong();
            scanner.useDelimiter(",");
            scanner.skip("-");
            secondID = scanner.nextLong();
            scanner.useDelimiter("-");
            if (scanner.hasNext()) {
                scanner.skip(",");
            }

            if (onlyTwice) {
                invalidIDSum += findInvalidIDsV1(firstID, secondID);
            } else {
                invalidIDSum += findInvalidIDsV2(firstID, secondID);
            }

        }

        scanner.close();

        System.out.println("Sum of invalid IDs: " + invalidIDSum);

    }

    private static Long findInvalidIDsV1(Long firstID, Long secondID) {
        String idToCheck;
        String firstHalfID;
        String secondHalfID;
        Long invalidIDSum = 0L;

        for (Long l = firstID; l <= secondID; l++) {

            idToCheck = l.toString();

            if (idToCheck.length() % 2 != 0) {
                continue;
            }

            firstHalfID = idToCheck.substring(0, idToCheck.length() / 2);
            secondHalfID = idToCheck.substring(idToCheck.length() / 2);

            if (firstHalfID.equals(secondHalfID)) {
                invalidIDSum += l;
            }

        }
        return invalidIDSum;
    }

    private static Long findInvalidIDsV2(Long firstID, Long secondID) {

        String idToCheck;
        Long invalidIDSum = 0L;

        String potentialRepeat;

        Set<Long> invalidIDs = new HashSet<>();

        for (long l = firstID; l <= secondID; l++) {

            idToCheck = Long.toString(l);

            for (int i = 0; i < idToCheck.length(); i++) {

                potentialRepeat = idToCheck.substring(0, i + 1);
                // System.out.println("Potential repeat: " + potentialRepeat);

                for (int j = i + 1; j + potentialRepeat.length() <= idToCheck.length(); j += potentialRepeat.length()) {
                    // System.out.println("j: " + j);

                    if (idToCheck.substring(j, j + potentialRepeat.length()).equals(potentialRepeat)) {
                        if (j + potentialRepeat.length() == idToCheck.length()) {
                            //System.out.println("Matched repeat: " + potentialRepeat + " in ID: " + idToCheck);
                            invalidIDs.add(l);
                            // invalidIDSum += l;
                        }
                    } else {
                        break;
                    }

                }

            }

        }

        for (Long invalidID : invalidIDs) {
            invalidIDSum += invalidID;
        }

        return invalidIDSum;
    }

}