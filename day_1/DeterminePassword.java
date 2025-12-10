package day_1;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class DeterminePassword {

    public static void main(String[] args) throws FileNotFoundException {
    
        File inputFile = new File("day_1/input.txt");
        findPassword(inputFile, true);

    }

    private static void findPassword(File inputFile, Boolean countEveryZero) throws FileNotFoundException {
    
        Scanner scanner = new Scanner(inputFile);

        final int startingPoint = 50;
        int currentPoint = startingPoint;
        String nextInstruction;
        String direction;
        int clicks;
        int timesAtZero = 0;

        while ( scanner.hasNextLine() ) {

            nextInstruction = scanner.nextLine();
            direction = nextInstruction.substring(0,1);
            clicks = Integer.parseInt(nextInstruction.substring(1));

            if ( direction.equals("R") ) {

                for ( int i = 0; i < clicks; i++ ) {
                    currentPoint++;
                    if ( currentPoint > 99 ) {
                        currentPoint = 0;
                        if ( countEveryZero ) timesAtZero++;
                    }
                }

            }
            else if ( direction.equals("L") ) {
                for ( int i = 0; i < clicks; i++ ) {
                    currentPoint--;
                    if ( currentPoint < 0 ) {
                        currentPoint = 99;
                    }
                    if ( currentPoint == 0 && countEveryZero ) {
                        timesAtZero++;
                    }
                }
            }

            if ( currentPoint == 0  && !countEveryZero ) {
                timesAtZero++;
            }

        }

        scanner.close();

        System.out.println("Times at 0: " + timesAtZero);

    }

}
