package day_6;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Scanner;

public class FindMathTotal {
    public static void main(String[] args) throws FileNotFoundException {

        File inputFile = new File("day_6/input.txt");
        // findMathTotalWrong(inputFile);
        findMathTotalRight(inputFile);

    }

    private static void findMathTotalRight(File inputFile) throws FileNotFoundException {

        Scanner scanner = new Scanner(inputFile);
        String nextLine;
        Long totalResultSum = 0L;
        ArrayList<ArrayList<Character>> allLines = new ArrayList<>();
        char operator = ' ';

        while (scanner.hasNextLine()) {

            nextLine = scanner.nextLine();
            ArrayList<Character> charLine = new ArrayList<>();
            for (int i = 0; i < nextLine.length(); i++) {
                charLine.add(nextLine.charAt(i));
            }
            allLines.add(charLine);

        }

        scanner.close();

        System.out.println("All lines read.");

        Boolean newGroup = true;
        Boolean stillBlank = true;
        Long singleResult = 0L;
        for (int i = 0; i < allLines.get(allLines.size() - 1).size(); i++) {
            if (newGroup) {
                operator = allLines.get(allLines.size() - 1).get(i);
                singleResult = 1L;
                if (operator == '+') {
                    singleResult = 0L;
                }
                newGroup = false;
            }
            String numString = "";
            for (int j = 0; j < allLines.size() - 1; j++) {
                if (allLines.get(j).get(i) != ' ') {
                    stillBlank = false;
                }
                numString += allLines.get(j).get(i);
            }
            if ( stillBlank ) {
                newGroup = true;
                totalResultSum += singleResult;
            }
            else {
                if (operator == '+') {
                    singleResult += Long.valueOf(numString.trim());
                } else {
                    singleResult *= Long.valueOf(numString.trim());
                }
                stillBlank = true;
            }
        }
        totalResultSum += singleResult;

        System.out.println("Total of all results: "+totalResultSum);

    }

    private static void findMathTotalWrong(File inputFile) throws FileNotFoundException {

        Scanner scanner = new Scanner(inputFile);
        String nextLine;
        Long totalResultSum = 0L;
        ArrayList<String[]> allLines = new ArrayList<>();

        while (scanner.hasNextLine()) {

            nextLine = scanner.nextLine();
            nextLine = nextLine.trim();

            String[] parts = nextLine.split("\s+");
            allLines.add(parts);

        }

        scanner.close();

        for (int i = 0; i < allLines.get(0).length; i++) {
            String operator = allLines.get(allLines.size() - 1)[i];
            Long singleResult = 1L;
            if (operator.equals("+")) {
                singleResult = 0L;
            }
            for (int j = allLines.size() - 2; j >= 0; j--) {
                if (operator.equals("+")) {
                    singleResult += Long.parseLong(allLines.get(j)[i]);
                } else {
                    singleResult *= Long.parseLong(allLines.get(j)[i]);
                }
            }
            totalResultSum += singleResult;
        }

        System.out.println("Total of all results: " + totalResultSum);

    }

}