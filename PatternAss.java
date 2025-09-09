package com.codegnan.patternexamples;

import java.util.Scanner;

public class PatternAss {

	public static void main(String[] args) {
			        int n = 4;  

			        for (int i = 0; i < n; i++) {
			            
			            for (int s = 0; s < n - i - 1; s++) {
			                System.out.print(" ");
			            }

			            int val = 1;
			            for (int j = 0; j <= i; j++) {
			                System.out.print(val + " ");
			              
			                val = val * (i - j) / (j + 1);
			            }
			            System.out.println();
			        }
			    }
			}
	   
