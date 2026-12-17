package org.example;

import java.io.File;
import java.io.FileNotFoundException;
import java.math.BigDecimal;
import java.util.Scanner;

public class task2 {
    public static void main(String[] args) throws FileNotFoundException {

        if (args.length != 2) {
            System.out.println("Необходимо передать два пути к файлам.");
            return;
        }

        try (Scanner ellipseScanner = new Scanner(new File(args[0]));
             Scanner pointsScanner = new Scanner(new File(args[1]))) {

            BigDecimal x0 = readDecimal(ellipseScanner);
            BigDecimal y0 = readDecimal(ellipseScanner);

            BigDecimal a = readDecimal(ellipseScanner);
            BigDecimal b = readDecimal(ellipseScanner);

            if (a.signum() <= 0 || b.signum() <= 0) {
                throw new IllegalArgumentException(
                        "Радиусы эллипса должны быть положительными."
                );
            }

            StringBuilder output = new StringBuilder();
            int pointCount = 0;

            while (pointsScanner.hasNext()) {

                if (pointCount >= 100) {
                    throw new IllegalArgumentException(
                            "Количество точек не должно превышать 100."
                    );
                }

                BigDecimal x = readDecimal(pointsScanner);
                BigDecimal y = readDecimal(pointsScanner);

                int result = checkPoint(x, y, x0, y0, a, b);

                output.append(result).append(System.lineSeparator());

                pointCount++;
            }

            if (pointCount == 0) {
                throw new IllegalArgumentException(
                        "Файл с точками пуст."
                );
            }

            System.out.print(output);

        }
    }

    static BigDecimal readDecimal(Scanner scanner) {

        if (!scanner.hasNext()) {
            throw new IllegalArgumentException(
                    "В файле недостаточно данных."
            );
        }

        return new BigDecimal(scanner.next());
    }

    static int checkPoint(
            BigDecimal x,
            BigDecimal y,
            BigDecimal x0,
            BigDecimal y0,
            BigDecimal a,
            BigDecimal b
    ) {

        BigDecimal dx = x.subtract(x0);
        BigDecimal dy = y.subtract(y0);

        BigDecimal a2 = a.pow(2);
        BigDecimal b2 = b.pow(2);

        BigDecimal dx2 = dx.pow(2);
        BigDecimal dy2 = dy.pow(2);

        BigDecimal left = dx2.multiply(b2)
                .add(dy2.multiply(a2));

        BigDecimal right = a2.multiply(b2);

        int comparison = left.compareTo(right);

        if (comparison == 0) {
            return 0;
        } else if (comparison < 0) {
            return 1;
        } else {
            return 2;
        }
    }
}
