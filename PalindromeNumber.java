package com.codegnane.ControlStatements;
import java.util.Scanner;
public class PalindromeNumber {
public static void main(String[] args) {
 Scanner scanner = new Scanner(System.in);
 System.out.println("Enter the Number: ");
 int Number = scanner.nextInt();
 int originalNumber = Number;
 int rev = 0;
 while(Number>0) {
	 int digit = Number % 10;
	 rev = rev * 10 + digit;
	 Number = Number/10;
 }
 if(originalNumber == rev) {
	System.out.println(originalNumber+"is a palindrome");
	}
else {
	System.out.println(originalNumber+"is not a palindrome");
}
scanner.close();
}

}
