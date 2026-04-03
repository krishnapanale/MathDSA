package math;

import java.util.*;

public class SeriesOfPrime {
	public static void main(String[] args) {
		int a = 2;
		int b = 100;
		ArrayList<Integer> list = new ArrayList<>();
		for (int i = a; i <= b; i++) {
			if (isPrime(i)) {

				list.add(i);
			}
		}

		for (int ele : list) {
			System.out.print(ele + " ");
		}
	}

	private static boolean isPrime(int i) {
		
		if(i<=1) return false;
		
		for(int j=2;j*j<=i;j++) {
			if(i%j==0) {
				return false;
			}
		}
		return true;
		
		
		
//		int count = 0;
//		for (int j = 1; j * j <= i; j++) {
//			if (i % j == 0) {
//				count++;
//				if (i / j != i) {
//					count++;
//				}
//			}
//			if (count > 2) {
//				return false;
//			}
//		}
//		return true;

	}

}
