package day_3;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Scanner;

public class FindSquares {

    public static void main(String[] args) throws FileNotFoundException {
    
        File inputFile = new File("2026/day_3/input2.txt");
        findSquares(inputFile);

    }

    private static void findSquares(File inputFile) throws FileNotFoundException {

        int numSquares = 0;
        ArrayList<String> grid = new ArrayList<>();

        Scanner scanner = new Scanner(inputFile);

        while ( scanner.hasNextLine() ) {
            grid.add(scanner.nextLine());
        }

        scanner.close();

        int gridHeight = grid.size();
        int gridWidth = grid.get(0).length();

        for ( int outterRow=0; outterRow < gridHeight - 1; outterRow++ ) {
            
            for ( int outterColumn=0; outterColumn < gridWidth - 1; outterColumn++ ) {

                if ( grid.get(outterRow).charAt(outterColumn) == '#' ) {

                    for ( int innerRow = outterRow; innerRow < gridHeight; innerRow++ ) { 

                        for ( int innerColumn=outterColumn+1; innerColumn < gridWidth; innerColumn++ ) {

                            if ( grid.get(innerRow).charAt(innerColumn) == '#' ) {

                                if ( (innerRow == outterRow) ) {

                                    if ( (gridHeight > innerRow+innerColumn-outterColumn) ) {
                                        if ( grid.get(innerRow+innerColumn-outterColumn).charAt(outterColumn) == '#' && grid.get(innerRow+innerColumn-outterColumn).charAt(innerColumn) == '#' ) {
                                            numSquares++;
                                        }
                                    }

                                }
                                
                                else {

                                    int topRightColOffset = innerColumn - outterColumn;
                                    int topRightRowOffset = innerRow - outterRow;

                                    if ( (gridHeight > innerRow + topRightColOffset) && (outterColumn - topRightRowOffset >= 0) ) {
                                        if ( (grid.get(innerRow + topRightColOffset).charAt(innerColumn - topRightRowOffset) == '#' )  && (grid.get(outterRow + topRightColOffset).charAt(outterColumn - topRightRowOffset) == '#') ) {
                                            numSquares++;
                                        }
                                    }

                                }

                            }

                        }

                    }

                }

            }   

        }

        System.out.println("Squares Found: " + numSquares);
    }

}
