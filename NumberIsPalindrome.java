package math;

import java.util.*;

public class NumberIsPalindrome {

	// 1. Check if a number is palindrome or not

	public static void main(String[] args) {
		System.out.println("Enter number : ");
		Scanner sc = new Scanner(System.in);

		int n = sc.nextInt();
		int revno = 0;
		int dup = n;

		while (dup > 0) {
			int digit = dup % 10;
			revno = (revno * 10) + digit;
			dup = dup / 10;
		}

		if (n == revno) {
			System.out.println("Palindrome");
		} else {
			System.out.println("Not a Palindrome");
		}
	}

}
