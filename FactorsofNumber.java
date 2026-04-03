package math;

//Factors of a Given Number
//Problem Statement: Find all factors of a number or find all distinct divisors of a natural number.

////Input: n = 6
//Output: [1, 2, 3, 6]  
//Explanation: 6 is divisible by 1,2,3,6.
import java.util.*;

public class FactorsofNumber {

	static ArrayList<Integer> factors(int n) {
		ArrayList<Integer> list = new ArrayList<>();
		for (int i = 1; i <= n; i++) {
			if (n % i == 0) {
				list.add(i);
			}
		}
		return list;
	}

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Number :");

		int n = sc.nextInt();

		for (int ele : factors(n)) {
			System.out.print(ele + " ");
		}
		sc.close();
	}
}