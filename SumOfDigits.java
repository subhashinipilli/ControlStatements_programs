package com.codegnane.ControlStatements;

import java.util.Scanner;
public class SumOfDigits {
public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		  System.out.println("Enter the Number: ");
		  int num = scanner.nextInt();
		 // int temp = num;
		  int sum = 0;
		  int n = num;
			  while(num>0) {
				  int digit = num%10;
				  sum = sum + digit;
				  num = num/10;	  
			  }
		  
		  System.out.println("sum of digits in" + n + " = " +sum);
		 scanner.close();
			}

		}


	

