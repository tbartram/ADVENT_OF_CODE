package day_6;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;
import java.util.HashMap;
import java.util.Set;
import java.util.HashSet;
import java.util.ArrayList;

public class BuildGrid {

    public static void main(String[] args) throws FileNotFoundException {
    
        File inputFile = new File("2026/day_6/input2.txt");
        buildGrid(inputFile);

    }

    private static void buildGrid(File inputFile) throws FileNotFoundException {

        Scanner scanner = new Scanner(inputFile);
        HashMap<Integer, Set<Integer>> orthogonals = new HashMap<Integer, Set<Integer>>();

        while ( scanner.hasNextLine() ) {

            String instruction = scanner.nextLine();

            String[] outterParts = instruction.split("-");
            int lightNode = Integer.parseInt(outterParts[0]);
            String[] innerParts = outterParts[1].split(",");

            Set<Integer> orthogonalNodes = new HashSet<>();

            for ( String node : innerParts ) {

                int nodeInt = Integer.parseInt(node);

                orthogonalNodes.add(nodeInt);

                if ( orthogonals.containsKey(nodeInt) ) {
                    orthogonals.get(nodeInt).add(lightNode);
                } else {
                    Set<Integer> tempSet = new HashSet<>();
                    tempSet.add(lightNode);
                    orthogonals.put(nodeInt, tempSet);
                }

            }
            
            if ( orthogonals.containsKey(lightNode) ) {
                orthogonals.get(lightNode).addAll(orthogonalNodes);
            } else {
                orthogonals.put(lightNode, orthogonalNodes);
            }

        }

        scanner.close();

        Set<Integer> cornerNodes = new HashSet<>();
        Set<Integer> edgeNodes = new HashSet<>();

        for ( int node : orthogonals.keySet() ) {
            if ( orthogonals.get(node).size() == 2 ) {
                cornerNodes.add(node);
            }
            else if ( orthogonals.get(node).size() == 3 ) {
                edgeNodes.add(node);
            }
        }

        int[][] grid = build2DGrid(orthogonals, edgeNodes, cornerNodes);

        edgeNodes.addAll(cornerNodes);

        System.out.println("2026 Coordinates: {" + findProperOrientation(grid)[0] + "," + findProperOrientation(grid)[1] + "}");

    }

    private static int[] findProperOrientation(int[][] grid) {

        boolean coord2Correct = false;
        boolean coord3Correct = false;

        int[] proper1Coord = new int[]{47,30};
        int[] proper2Coord = new int[]{29,59};
        int[] proper3Coord = new int[]{56,35};

        int rotateCount = 0;
        boolean hasBeenFlipped = false;

        while ( !coord2Correct || !coord3Correct ) {

            coord2Correct = false;
            coord3Correct = false;

            int[] coord1 = findNodeCoordinates(grid, 1);
            int xOffset = proper1Coord[0] - coord1[0];
            int yOffset = proper1Coord[1] - coord1[1];

            int[] coord2 = findNodeCoordinates(grid, 2);
            if ( coord2[0] + xOffset == proper2Coord[0] && coord2[1] + yOffset == proper2Coord[1] ) {
                coord2Correct = true;
            }
            
            int[] coord3 = findNodeCoordinates(grid, 3);
            if ( coord3[0] + xOffset == proper3Coord[0] && coord3[1] + yOffset == proper3Coord[1] ) {
                coord3Correct = true;
            }

            if ( coord2Correct && coord3Correct ) {
                int[] coord2026 = findNodeCoordinates(grid, 2026);
                return new int[]{coord2026[0]+xOffset, coord2026[1]+yOffset};
            }

            if ( rotateCount < 4 ) {

                rotateGrid(grid);
                rotateCount++;

            }
            else if ( !hasBeenFlipped ){

                flipGridHorizontally(grid);
                hasBeenFlipped = true;
                rotateCount = 0;

            }
            else {
                System.out.println("Unable to find proper orientation for the grid.");
                return new int[]{-1, -1};
            }

        }

        return new int[]{-1, -1};
    }

    private static int findMiddleNode(HashMap<Integer, Set<Integer>> orthogonals, ArrayList<Integer> edgeNodes) {

        Set<Integer> nextLayerNodes = new HashSet<>();
        Set<Integer> visited = new HashSet<>();

        for ( int i = 0; i < edgeNodes.size(); i++ ) {

            for ( int neighbor : orthogonals.get(edgeNodes.get(i)) ) {

                if ( !visited.contains(neighbor) ) {
                    visited.add(neighbor);
                    if ( orthogonals.get(neighbor).size() == 4 ) {
                        nextLayerNodes.add(neighbor);
                    }
                }

            }

            if ( i == edgeNodes.size() - 1 ) {
                
                if ( nextLayerNodes.size() == 1 ) {
                    return nextLayerNodes.iterator().next();
                }
                else { 
                    edgeNodes = new ArrayList<>(nextLayerNodes);
                    nextLayerNodes = new HashSet<>();
                    i = -1;
                }

            }

        }

        return -1;

    }

    private static int[][] build2DGrid(HashMap<Integer, Set<Integer>> orthogonals, Set<Integer> edgeNodes, Set<Integer> cornerNodes) {

        int gridSize = (edgeNodes.size() / 4) + 2;
        int[][] grid = new int[gridSize][gridSize];

        Set<Integer> visitedNodes = new HashSet<>();

        int currentNode = cornerNodes.iterator().next();

        for ( int i = 0; i < gridSize; i++ ) {
            for ( int j = 0; j < gridSize; j++ ) {
                if ( i == 0 && j == 0 ) {
                    grid[i][j] = currentNode;
                    visitedNodes.add(currentNode);
                } 
                else if ( i == 0 ) {
                    for ( int neighbor : orthogonals.get(currentNode) ) {
                        if ( !visitedNodes.contains(neighbor) && orthogonals.get(neighbor).size() != 4 ) {
                            grid[i][j] = neighbor;
                            visitedNodes.add(neighbor);
                            currentNode = neighbor;
                            break;
                        }
                    }
                } 
                else {
                    for ( int neighbor : orthogonals.get(currentNode) ) {
                        if ( !visitedNodes.contains(neighbor) && orthogonals.get(neighbor).contains(grid[i-1][j]) ) {
                            grid[i][j] = neighbor;
                            visitedNodes.add(neighbor);
                            currentNode = neighbor;
                            break;
                        }
                    }
                }

            }

            currentNode = grid[i][0];

        }

        return grid;

    }

    private static void flipGridVertically(int[][] grid) {

        int n = grid.length;

        for (int i = 0; i < n / 2; i++) {

            for (int j = 0; j < n; j++) {

                int temp = grid[i][j];
                grid[i][j] = grid[n - i - 1][j];
                grid[n - i - 1][j] = temp;

            }
            
        }

    }

    private static void flipGridHorizontally(int[][] grid) {

        int n = grid.length;

        for (int i = 0; i < n; i++) {

            for (int j = 0; j < n / 2; j++) {

                int temp = grid[i][j];
                grid[i][j] = grid[i][n - j - 1];
                grid[i][n - j - 1] = temp;

            }

        }

    }

    private static void rotateGrid(int[][] grid) {

        int n = grid.length;

        for (int i = 0; i < n / 2; i++) {

            for (int j = i; j < n - i - 1; j++) {

                int temp = grid[i][j];

                grid[i][j] = grid[n - j - 1][i];
                grid[n - j - 1][i] = grid[n - i - 1][n - j - 1];
                grid[n - i - 1][n - j - 1] = grid[j][n - i - 1];
                grid[j][n - i - 1] = temp;

            }

        }

    }

    private static int[] findNodeCoordinates(int[][] grid, int i) {

        for ( int row = 0; row < grid.length; row++ ) {

            for ( int col = 0; col < grid[row].length; col++ ) {

                if ( grid[row][col] == i ) {
                    return new int[]{col, row};
                }

            }

        }

        return new int[]{-1, -1};
    }

}