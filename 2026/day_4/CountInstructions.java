package day_4;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Scanner;

public class CountInstructions {

    public static void main(String[] args) throws FileNotFoundException {
    
        File inputFile = new File("2026/day_4/input2.txt");
        countInstructionsByLine(inputFile);
        countInstructionsByFile(inputFile);

    }

    private static void countInstructionsByFile(File inputFile) throws FileNotFoundException {

        Scanner scanner = new Scanner(inputFile);
        StringBuilder barcode = new StringBuilder();

        while ( scanner.hasNextLine() ) {

            barcode.append(scanner.nextLine());

        }

        scanner.close();

        int totalInstructions = countInstructionsForBarcode(barcode.toString());

        System.out.println("Total Instructions By File: " + totalInstructions);

    }


    private static void countInstructionsByLine(File inputFile) throws FileNotFoundException {

        Scanner scanner = new Scanner(inputFile);
        int totalInstructions = 0;

        while ( scanner.hasNextLine() ) {

            String barcode = scanner.nextLine();
            totalInstructions += countInstructionsForBarcode(barcode);

        }

        scanner.close();

        System.out.println("Total Instructions By Line: " + totalInstructions);

    }

    private static int countInstructionsForBarcode(String barcode) {

        ArrayList<Character> uniqueChars = uniqueChars(barcode);
        int numInstructions = 0;

        if ( (uniqueChars.size() == 0) || (uniqueChars.size() == 1) ) {
            numInstructions = 1;
        }
        else {

            boolean validChunk = true;

            for ( int chunkSize = uniqueChars.size(); chunkSize <= barcode.length(); chunkSize++ ) {

                int endOfNextChunk = chunkSize;
                int prevChunkEnd = 0;

                String chunk1 = barcode.substring(0, endOfNextChunk);
                
                do {

                    endOfNextChunk += chunkSize;
                    prevChunkEnd = endOfNextChunk - chunkSize;
                    if ( endOfNextChunk > barcode.length() ) {
                        endOfNextChunk = barcode.length();
                    }

                    validChunk = true;

                    String chunk2 = barcode.substring(prevChunkEnd, endOfNextChunk);

                    if ( !matches(chunk1, chunk2) ) {
                        validChunk = false;
                        break;
                    }

                    chunk1 = getCurrentChunk(chunk1, chunk2);
                    
                } while ( endOfNextChunk < barcode.length() );
                
                if ( validChunk ) {
                    numInstructions = chunkSize;
                    break;
                }

            }

        }

        return numInstructions;

    }

    private static String getCurrentChunk(String chunk1, String chunk2) {

        StringBuilder currentChunk = new StringBuilder();

        for ( int i = 0; i < chunk2.length(); i++ ) {
            
            char c1 = chunk1.charAt(i);
            char c2 = chunk2.charAt(i);

            if ( c1 == '?' && c2 != '?' ) {
                currentChunk.append(c2);
            }
            else {
                currentChunk.append(c1);
            }

        }
        
        return currentChunk.toString();

    }

    private static boolean matches(String chunk1, String chunk2) {

        if ( chunk1.length() < chunk2.length() ) {
            return false;
        }

        for ( int i = 0; i < chunk2.length(); i++ ) {
            char c1 = chunk1.charAt(i);
            char c2 = chunk2.charAt(i);
            if ( c1 != c2 && c1 != '?' && c2 != '?' ) {
                return false;
            }
        }

        return true;

    }

    private static ArrayList<Character> uniqueChars(String barcode) {

        ArrayList<Character> uniqueChars = new ArrayList<>();

        for ( char c : barcode.toCharArray() ) {

            if ( !uniqueChars.contains(c) && c != '?' ) {
                uniqueChars.add(c);
            }

        }

        return uniqueChars;

    }

}