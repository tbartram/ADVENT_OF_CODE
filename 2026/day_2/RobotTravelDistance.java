package day_2;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class RobotTravelDistance {

    public static void main(String[] args) throws FileNotFoundException {
    
        File inputFile = new File("2026/day_2/input4.txt");
        robotTravelDistance(inputFile, true);

    }

    private static void robotTravelDistance(File inputFile, Boolean maximize) throws FileNotFoundException {
    
        List<Character> sequenceList = new ArrayList<>();
        sequenceList.add('r');
        sequenceList.add('o');
        sequenceList.add('y');
        sequenceList.add('g');
        sequenceList.add('b');
        sequenceList.add('v');
        int currIndex = 0;

        int dinstanceTravelled = 0;

        Scanner scanner = new Scanner(inputFile);

        while ( scanner.hasNextLine() ) {

            String line = scanner.nextLine();

            if ( maximize ) {

                StringBuilder reprogrammedLine = new StringBuilder();

                reprogrammedLine.repeat(String.valueOf(sequenceList.get(0)), (int) line.chars().filter(c -> c == sequenceList.get(0)).count());
                for ( int i = sequenceList.size() - 1; i > 0; i-- ) {

                    char color = sequenceList.get(i);
                    reprogrammedLine.repeat(String.valueOf(color), (int) line.chars().filter(c -> c == color).count());
                    
                }

                line = reprogrammedLine.toString();

            }

            for (int i = 0; i < line.length(); i++) {
                
                char nextStop = line.charAt(i);
                int nextIndex = sequenceList.indexOf(nextStop);

                if ( nextIndex > currIndex ) {
                    dinstanceTravelled += nextIndex - currIndex;
                }
                else {
                    dinstanceTravelled += sequenceList.size() - 1 - currIndex + nextIndex + 1;
                }

                currIndex = nextIndex;

            }

        }

        scanner.close();

        System.out.println("Distance Travelled: " + dinstanceTravelled);
    }

}
