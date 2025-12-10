package day_3;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class FindMaxJoltage {

    public static void main(String[] args) throws FileNotFoundException {

        File inputFile = new File("day_3/input.txt");
        findMaxJoltage(inputFile, 12);

    }

    private static void findMaxJoltage(File inputFile, int numBatteries) throws FileNotFoundException {

        Scanner scanner = new Scanner(inputFile);
        String bank;
        List<Integer> bankList;
        Long sumOfMaxJoltage = 0L;
        String longString = "";

        while (scanner.hasNextLine()) {
            ArrayList<Integer> highestJoltages = new ArrayList<>();

            bank = scanner.nextLine();
            bankList = new ArrayList<>();

            for (char c : bank.toCharArray()) {
                bankList.add(Integer.parseInt(String.valueOf(c)));
            }

            int i = 9;
            while (i > 0 && highestJoltages.size() < numBatteries) {
                if (bankList.contains(i)
                        && (bankList.size() - bankList.indexOf(i) >= numBatteries - highestJoltages.size())) {
                    highestJoltages.add(i);
                    bankList = bankList.subList(bankList.indexOf(i) + 1, bankList.size());
                    i = 9;
                } else {
                    i--;
                }
            }

            longString = "";
            for (int j = 0; j < highestJoltages.size(); j++) {
                longString += highestJoltages.get(j).toString();
            }
            sumOfMaxJoltage += Long.valueOf(longString);

        }

        scanner.close();

        System.out.println("Sum of maximum joltage: " + sumOfMaxJoltage);

    }
}