package math;

public class BinarytoDecimal {
	public static void main(String[] args) {

		int n = 111;
		int pow = 1;
		int ans = 0;

		while (n > 0) {
			int rem = n % 10;
			ans += pow * rem;
			pow *= 2;
			n = n / 10;
		}

		System.out.println(ans);
	}
}