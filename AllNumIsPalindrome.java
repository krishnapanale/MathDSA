package math;

//1.	Check if all from min to max number is palindrome or not

import java.util.*;

public class AllNumIsPalindrome {
	public static void main(String[] args) {
		System.out.println("Enter number : ");
		Scanner sc = new Scanner(System.in);

		int min = sc.nextInt();
		int max = sc.nextInt();

		for (int i = min; i <= max; i++) {
			int revno = 0;
			int dup = i;

			while (dup > 0) {
				int digit = dup % 10;
				revno = (revno * 10) + digit;
				dup = dup / 10;
			}
			if (i == revno) {
				System.out.print(i + " ");
			}
		}

	}
}
