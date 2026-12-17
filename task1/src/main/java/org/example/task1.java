package org.example;

import java.util.Scanner;

public class task1 {
    static void main() {
        Scanner scanner = new Scanner(System.in);

        int n1 = scanner.nextInt();
        int m1 = scanner.nextInt();
        String path1 = getPath(n1,m1);
        int n2 = scanner.nextInt();
        int m2 = scanner.nextInt();
        String path2 = getPath(n2,m2);

        System.out.println(path1+path2);

    }

    public static String getPath(int n, int m){
        int[] mas = new int[n];

        for (int i = 0; i < n; i++) {
            mas[i]= i+1;
        }

        int currentIndex = 0;
        StringBuilder path = new StringBuilder();

        do {
            path.append(mas[currentIndex]);
            currentIndex = (currentIndex + m -1) % n;
        } while(currentIndex != 0);
        return String.valueOf(path);
    }
}
