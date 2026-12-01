package day_8;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Scanner;

public class CircuitBuilder {

    public static void main(String[] args) throws FileNotFoundException {

        File inputFile = new File("day_8/input.txt");
        findCircuits(inputFile);

    }

    public static void findCircuits(File inputFile) throws FileNotFoundException {

        Scanner scanner = new Scanner(inputFile);
        ArrayList<Point> points = new ArrayList<>();

        while (scanner.hasNextLine()) {
            String line = scanner.nextLine();
            String[] coords = line.split(",");
            int x = Integer.parseInt(coords[0].trim());
            int y = Integer.parseInt(coords[1].trim());
            int z = Integer.parseInt(coords[2].trim());
            points.add(new CircuitBuilder().new Point(x, y, z));
        }

        scanner.close();

        ArrayList<ArrayList<Point>> circuits = new ArrayList<>();
        Boolean mergedCircuits = false;

        for (int i = 0; i < 1000; i++) {
            PointPair closestPoints = new CircuitBuilder().findNextTwoClosestPointsImproved(points, circuits);

            // System.out.println("Closest points found: (" + closestPoints.pointA.x + "," + closestPoints.pointA.y + ","
            //         + closestPoints.pointA.z + ") and (" + closestPoints.pointB.x + "," + closestPoints.pointB.y + ","
            //         + closestPoints.pointB.z + ")");

            Boolean addedToCircuit = false;
            ArrayList<Point> pointsToRemove = null;

            for (ArrayList<Point> circuit : circuits) {
                if (circuit.contains(closestPoints.pointA) || circuit.contains(closestPoints.pointB)) {
                    for (ArrayList<Point> otherCircuit : circuits) {
                        if (otherCircuit == circuit) {
                            continue;
                        }
                        if ((otherCircuit.contains(closestPoints.pointA) || otherCircuit.contains(closestPoints.pointB)) && !mergedCircuits) {
                            mergedCircuits = true;
                            // System.out.println("Merging two circuits (" + circuit.size() + " + " + otherCircuit.size() + " junctions)");
                            for (Point point : otherCircuit) {
                                if (!circuit.contains(point)) {
                                    circuit.add(point);
                                }
                            }
                            pointsToRemove = otherCircuit;
                            addedToCircuit = true;
                            break;
                        }
                    }
                    if (!addedToCircuit) {
                        // System.out.println("Adding to existing circuit (" + circuit.size() + " -> " + (circuit.size() + 1) + " junctions)");
                        if (!circuit.contains(closestPoints.pointA)) {
                            addedToCircuit = true;
                            circuit.add(closestPoints.pointA);
                        } else if (!circuit.contains(closestPoints.pointB)) {
                            addedToCircuit = true;
                            circuit.add(closestPoints.pointB);
                        }
                    }
                }
            }
            if (pointsToRemove != null) {
                circuits.remove(pointsToRemove);
            }
            if (!addedToCircuit) {
                // System.out.println("Creating new circuit");
                ArrayList<Point> newCircuit = new ArrayList<>();
                newCircuit.add(closestPoints.pointA);
                newCircuit.add(closestPoints.pointB);
                circuits.add(newCircuit);
            }

            // System.out.println("After iteration " + (i + 1) + ":");
            // for (ArrayList<Point> circuit : circuits) {
            //     System.out.println("Circuit: " + circuit.size() + " junctions");
            //     for (Point point : circuit) {
            //         System.out.print("(" + point.x + "," + point.y + "," + point.z + ") ");
            //     }
            //     System.out.println();
            // }
            // System.out.println();
        }

        circuits.sort((c1, c2) -> c2.size() - c1.size());
        int runningMultiplier = 1;
        for ( int i = 0; i < 3; i++ ) {
            runningMultiplier *= circuits.get(i).size();
        }

        System.out.println("Product of sizes of the three largest circuits: " + runningMultiplier);

    }

    private PointPair findNextTwoClosestPointsImproved(ArrayList<Point> points, ArrayList<ArrayList<Point>> circuits) {

        points.sort((p1, p2) -> {
            if (p1.x != p2.x) {
                return Integer.compare(p1.x, p2.x);
            } else if (p1.y != p2.y) {
                return Integer.compare(p1.y, p2.y);
            } else {
                return Integer.compare(p1.z, p2.z);
            }
        });

        double minDistance = Double.MAX_VALUE;
        Point closestPointA = null;
        Point closestPointB = null;

        for (int i = 0; i < points.size(); i++) {
            for (int j = i + 1; j < points.size(); j++) {
                if (inSameCicruit(points.get(i), points.get(j), circuits)) {
                    continue;
                }
                double distance = calculateDistance(points.get(i), points.get(j));
                if (distance < minDistance) {
                    minDistance = distance;
                    closestPointA = points.get(i);
                    closestPointB = points.get(j);
                } else {
                    break; // Since points are sorted, no need to check further
                }
            }
        }

        return new PointPair(closestPointA, closestPointB);

    }


    private PointPair findNextTwoClosestPoints(ArrayList<Point> points, ArrayList<ArrayList<Point>> circuits) {

        double minDistance = Double.MAX_VALUE;
        Point closestPointA = null;
        Point closestPointB = null;

        for (int i = 0; i < points.size(); i++) {
            for (int j = i + 1; j < points.size(); j++) {
                if (inSameCicruit(points.get(i), points.get(j), circuits)) {
                    continue;
                }
                double distance = calculateDistance(points.get(i), points.get(j));
                if (distance < minDistance) {
                    minDistance = distance;
                    closestPointA = points.get(i);
                    closestPointB = points.get(j);
                }
            }
        }

        return new PointPair(closestPointA, closestPointB);

    }

    private Boolean inSameCicruit(Point pointA, Point pointB, ArrayList<ArrayList<Point>> circuits) {
        for (ArrayList<Point> circuit : circuits) {
            if (circuit.contains(pointA) && circuit.contains(pointB)) {
                return true;
            }
        }
        return false;
    }

    private double calculateDistance(Point p1, Point p2) {
        return Math.sqrt(Math.pow(p2.x - p1.x, 2) + Math.pow(p2.y - p1.y, 2) + Math.pow(p2.z - p1.z, 2));
    }

    private class PointPair {
        Point pointA;
        Point pointB;

        public PointPair(Point pointA, Point pointB) {
            this.pointA = pointA;
            this.pointB = pointB;
        }
    }

    private class Point {
        int x;
        int y;
        int z;

        public Point(int x, int y, int z) {
            this.x = x;
            this.y = y;
            this.z = z;
        }
    }

}
