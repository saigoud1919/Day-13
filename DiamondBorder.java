package com.codegnan.patternexamples;

import java.util.Scanner;

public class DiamondBorder{
    public static void main(String[] args) {
        int n = 4;

       
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= n * 2 - 1; j++) {
                if (j == n - i + 1 || j == n + i - 1) {
                    System.out.print("*");
                } else {
                    System.out.print(" ");
                }
            }
            System.out.println();
        }

     
        for (int i = n - 1; i >= 1; i--) {
            for (int j = 1; j <= n * 2 - 1; j++) {
                if (j == n - i + 1 || j == n + i - 1) {
                    System.out.print("*");
                } else {
                    System.out.print(" ");
                }
            }
            System.out.println();
        }
    }
}
