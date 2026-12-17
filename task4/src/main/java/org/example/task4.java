
package org.example;

import java.io.File;
import java.io.FileNotFoundException;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Scanner;

public class task4 {

    private static final BigInteger MAX_MOVES = BigInteger.valueOf(20);

    public static void main(String[] args) {

        if (args.length != 1) {
            System.out.println("Передайте путь к файлу.");
            return;
        }

        try {
            List<BigInteger> nums = readNumbers(args[0]);

            if (nums.isEmpty()) {
                System.out.println("Файл не содержит чисел.");
                return;
            }

            Collections.sort(nums);

            BigInteger median = nums.get(nums.size() / 2);

            BigInteger moves = calculateMoves(nums, median);

            if (moves.compareTo(MAX_MOVES) <= 0) {
                System.out.println(moves);
            } else {
                System.out.println(
                        "20 ходов недостаточно для приведения всех элементов массива к одному числу"
                );
            }

        } catch (FileNotFoundException e) {
            System.out.println("Файл не найден: " + args[0]);

        } catch (NumberFormatException e) {
            System.out.println("Файл содержит некорректные данные.");
        }
    }

    static List<BigInteger> readNumbers(String filePath)
            throws FileNotFoundException {

        List<BigInteger> numbers = new ArrayList<>();

        try (Scanner scanner = new Scanner(new File(filePath))) {

            while (scanner.hasNext()) {
                String value = scanner.next();

                numbers.add(new BigInteger(value));
            }
        }

        return numbers;
    }

    static BigInteger calculateMoves(
            List<BigInteger> nums,
            BigInteger median
    ) {

        BigInteger moves = BigInteger.ZERO;

        for (BigInteger num : nums) {

            BigInteger difference = num.subtract(median).abs();

            moves = moves.add(difference);

            if (moves.compareTo(MAX_MOVES) > 0) {
                return moves;
            }
        }

        return moves;
    }
}
