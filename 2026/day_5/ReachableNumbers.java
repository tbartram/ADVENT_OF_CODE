package day_5;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;
import java.util.HashSet;
import java.util.Set;
import java.util.ArrayList;

public class ReachableNumbers {

    public static void main(String[] args) throws FileNotFoundException {
    
        File inputFile = new File("2026/day_5/input2.txt");
        reachableNumbers(inputFile);

    }

    private static void reachableNumbers(File inputFile) throws FileNotFoundException {

        Scanner scanner = new Scanner(inputFile);
        String buttonsList = "";

        while ( scanner.hasNextLine() ) {
            buttonsList = scanner.nextLine();
        }

        scanner.close();

        ArrayList<String> buttonsListArray = new ArrayList<>();

        for ( String button : buttonsList.split(" ") ) {
            buttonsListArray.add(button.replace("[", "").replace("]", ""));
        }

        Set<Integer> reachableNumbers = calculateReachableNumbers(buttonsListArray, 0);

        System.out.println("Buttons: " + buttonsListArray.toString());
        System.out.println("Reachable Numbers: " + new ArrayList<>(reachableNumbers).toString());

        int sumOfReachableNumbers = 0;
        for ( int number : reachableNumbers ) {
            sumOfReachableNumbers += number;
        }
        System.out.println("Sum of Reachable Numbers: " + sumOfReachableNumbers);

    }

    private static Set<Integer> calculateReachableNumbers(ArrayList<String> buttonsListArray, int maxLevels) {

        Set<Integer> reachableNumbers = new HashSet<>();

        Set<Integer> currentLevelNumbers = new HashSet<>();
        Set<Integer> nextLevelNumbers = new HashSet<>();

        reachableNumbers.add(0);
        currentLevelNumbers.addAll(reachableNumbers);

        int numLevels = 0;
        int lastLevelSize = reachableNumbers.size();

        do {

            numLevels++;
            nextLevelNumbers = new HashSet<>();
            lastLevelSize = reachableNumbers.size();

            for ( String button : buttonsListArray ) {

                for ( int number : currentLevelNumbers ) {

                    int newNumber = applyButton(number, button);

                    if ( Long.toString(Math.abs((long) newNumber)).length() < 5 ) {
                        nextLevelNumbers.add(newNumber);
                    }

                }

            }

            reachableNumbers.addAll(nextLevelNumbers);
            currentLevelNumbers = nextLevelNumbers;

        } while ( reachableNumbers.size() > lastLevelSize && ( numLevels < maxLevels || maxLevels == 0 ) );

        return reachableNumbers;

    }

    private static int applyButton(int current, String button) {

        // the [A] case
        if ( isNumber(button) ) {

            int buttonValue = Integer.parseInt(button);

            if ( current == 0 ) {
                return buttonValue;
            }
            else { 
                return Integer.parseInt(String.valueOf(current) + buttonValue);
            }

        }

        // the [*A] case
        else if ( button.startsWith("*") ) {

            int buttonValue = Integer.parseInt(button.substring(1));
            return current *= buttonValue;

        }

        // the [/A] case
        else if ( button.startsWith("/") ) {

            int buttonValue = Integer.parseInt(button.substring(1));
            return current /= buttonValue;

        }

        // the [A->B] case
        else if ( button.contains("->") ) {

            String[] parts = button.split("->");
            String from = parts[0];
            String to = parts[1];
            return Integer.parseInt(String.valueOf(current).replace(from, to));
            
        }

        // the [oct] case
        else if ( button.equals("oct") ) {
            return Integer.parseInt(Integer.toOctalString(current));
        }

        // the [bksp] case
        else {

            if ( current <= 9 ) {
                return 0;
            }

            else {

                String currentStr = String.valueOf(current);
                return Integer.parseInt(currentStr.substring(0, currentStr.length() - 1));

            }

        }

    }

    private static boolean isNumber(String str) {
        
        try {

            Integer.parseInt(str);
            return true;

        } catch (NumberFormatException e) {

            return false;

        }

    }

}