package math;

import java.util.*;

public class CheckNumIsPrime {
	public static void main(String[] args) {
		System.out.println("Enter number : ");
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();
		boolean flag = false;
		int count = 0;

		if (n <= 1) {
			flag = false;
		} else {
			for (int i = 1; i * i <= n; i++) {
				if (n % i == 0) {
					count++;
					if (n / i != i) {
						count++;
					}
				}
				if (count > 2) {
					flag = false;
					break;
				}
				System.out.println(count);
			}
		}
		if (flag) {
			System.out.println("Prime Number");
		} else {
			System.out.println("Not A Prime");
		}
	}

}
