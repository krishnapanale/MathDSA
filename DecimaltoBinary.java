package math;


public class DecimaltoBinary {
	public static void main(String[] args) {

		int n = 7;
		int pow = 1;
		int ans = 0;

		while (n > 0) {
			int rem = n % 2;
			ans += pow * rem;
			pow *= 10;
			n = n / 2;
		}

		System.out.println(ans);
	}
}
