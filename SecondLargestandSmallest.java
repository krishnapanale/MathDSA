package math;

//3.	Check if a number is prime or not

import java.util.*;

public class SecondLargestandSmallest {
	public static void main(String[] args) {
		int[] arr = { 56, 34, 56, 67, 8, 9, 23, 66, 88, 67, 98 };
		int large = Integer.MIN_VALUE;
		int seclar = Integer.MIN_VALUE;
		int small = Integer.MAX_VALUE;
		int secsmall = Integer.MAX_VALUE;

		for (int i = 0; i < arr.length; i++) {
			if (arr[i] > large) {
				seclar = large;
				large = arr[i];
			} else if (arr[i] > seclar && arr[i] != large) {
				seclar = arr[i];
			}

			if (arr[i] < small) {
				secsmall = small;
				small = arr[i];
			} else if (arr[i] < secsmall && arr[i] != small) {
				secsmall = arr[i];
			}
		}
		System.out.println("Second Largest :" + seclar + "  " + "Second Smallest :" + secsmall);
	}
}
