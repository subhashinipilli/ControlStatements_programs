package com.codegnane.ControlStatements;
import java.util.Scanner;
public class CountOfDigits {
 public static void main(String[] args) {
  Scanner scanner = new Scanner(System.in);
  System.out.println("Enter the Number: ");
  int num = scanner.nextInt();
  int count = 0;
  int n = num;
  if(num==0) {
	 count = 1;
  }
  else {
	  while(n!=0) {
		  n = n/10;
		  count++;
		  
	  }
  }
  System.out.println("Number of digits in" + num + " = " +count);
 scanner.close();
	}

}
