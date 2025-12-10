package day_4;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class FindPaperRolls {

    public static void main(String[] args) throws FileNotFoundException {

        File inputFile = new File("day_4/input.txt");
        findPaperRolls(inputFile, true);

    }

    private static void findPaperRolls(File inputFile, Boolean recursion) throws FileNotFoundException {

        Scanner scanner = new Scanner(inputFile);
        List<List<Character>> rollSlots = new ArrayList<>();

        while (scanner.hasNextLine()) {

            String row = scanner.nextLine();
            List<Character> slotRow = new ArrayList<>();
            for (char slot : row.toCharArray()) {
                slotRow.add(slot);
            }
            rollSlots.add(slotRow);

        }

        scanner.close();

        for (List<Character> slotRow : rollSlots) {
            for (Character slot : slotRow) {
                System.out.print(slot);
            }
            System.out.println();
        }

        int adjacentRolls = 0;
        int recursiveAccessibleRolls = 0;
        int accessibleRolls = 0;

        do {

            recursiveAccessibleRolls = accessibleRolls;

            for ( int i = 0; i < rollSlots.size(); i++) {

                for ( int j = 0; j < rollSlots.get(i).size(); j++) {

                    adjacentRolls = 0;

                    if ( rollSlots.get(i).get(j) == 'x' ) {
                        rollSlots.get(i).set(j, '.');
                    }

                    if ( rollSlots.get(i).get(j) == '.' ) {
                        continue;
                    }
                    else {
                        // XXX
                        // .O.
                        // ...
                        if ( i - 1 >= 0 ) {
                            if ( j - 1 >= 0 ) {
                                if ( rollSlots.get(i-1).get(j-1) == '@' ) {
                                    adjacentRolls++;
                                }
                            }
                            if ( rollSlots.get(i-1).get(j) == '@' ) {
                                adjacentRolls++;
                            }
                            if ( j + 1 < rollSlots.get(i).size() ) {
                                if ( rollSlots.get(i-1).get(j+1) == '@' ) {
                                    adjacentRolls++;
                                }
                            }
                        }
                        // ...
                        // .OX
                        // ..X
                        if ( j + 1 < rollSlots.get(i).size() ) {
                            if ( rollSlots.get(i).get(j+1) == '@' ) {
                                adjacentRolls++;
                            }
                            if ( i + 1 < rollSlots.size() ) {
                                if ( rollSlots.get(i+1).get(j+1) == '@' ) {
                                    adjacentRolls++;
                                }
                            }
                        }
                        // ...
                        // .O.
                        // XX.
                        if ( i + 1 < rollSlots.size() ) {
                            if ( rollSlots.get(i+1).get(j) == '@' ) {
                                adjacentRolls++;
                            }
                            if ( j - 1 >= 0 ) {
                                if ( rollSlots.get(i+1).get(j-1) == '@' ) {
                                    adjacentRolls++;
                                }
                            }
                        }
                        // ...
                        // XO.
                        // ...
                        if ( j - 1 >= 0 ) {
                            if ( rollSlots.get(i).get(j-1) == '@' ) {
                                adjacentRolls++;
                            }
                        }
                    }

                    if ( adjacentRolls < 4 ) {
                        rollSlots.get(i).set(j, 'x');
                        accessibleRolls++;
                    }
                }

            }

        } while ( recursiveAccessibleRolls != accessibleRolls && recursion );

        System.out.println("Accessible Rolls: " + accessibleRolls);

    }

}
