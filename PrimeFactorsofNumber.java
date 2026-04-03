package math;

//Print all Prime Factors of the given number
//Given an integer N, print all of its prime factors.
//Input: N = 60
//Output: 2, 3, 5  
//Explanation: All factors/divisors of 60 include: 1, 2, 3, 4, 5, 6, 10, 12, 18, 20, 30, 60. Out of these only 2, 3 and 5 are prime.
//Input: N = 35
//Output: 5, 7
//Explanation: All factors/divisors of 35 include: 1, 5, 7, 35. Out of these, only 5 and 7 are prime.
import java.util.*;

public class PrimeFactorsofNumber {

	private static boolean isPrime(int n) {
		int count = 0;
		for (int i = 1; i * i <= n; i++) {
			if (n % i == 0) {
				count++;
				if (n / i != i) {
					count++;
				}
				if (count > 2) {
					break;
				}
			}
		}
		return count == 2;
	}

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Number :");

		int n = sc.nextInt();

		for (int i = 2; i <= n; i++) {
			if (isPrime(i) && n % i == 0) {
				System.out.print(i + " ");

			}
		}
		sc.close();
	}
}
