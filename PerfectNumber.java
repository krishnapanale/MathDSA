package math;

//Check whether a number is Perfect Number or not

//Write a program to find whether a number is a perfect number or not.

//A perfect number is defined as a number that is the sum of its proper divisors ( all its positive divisors excluding itself).

//Example 1:
//Input: n=6
//Output: 6 is a perfect number

import java.util.*;

public class PerfectNumber {
	static boolean perfectnum(int n) {
		int sum = 0;
		for (int i = 1; i < n; i++) {
			if (n % i == 0) {
				sum = sum + i;
			}
		}
		return sum == n;
	}

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Number :");

		int n = sc.nextInt();
		if (perfectnum(n)) {
			System.out.println(n + " is a Perfect Number");
		} else {
			System.out.println(n + " is Not a Perfect Number");
		}
		sc.close();
	}
}
