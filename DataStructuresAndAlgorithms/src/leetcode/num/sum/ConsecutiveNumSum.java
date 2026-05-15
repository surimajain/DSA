package leetcode.num.sum;

public class ConsecutiveNumSum {
	public static void main(String[] args) {
		int n = 5;
		System.out.println(consecutiveNumbersSum(n));
	}

	public static int consecutiveNumbersSum(int n) {
		int cnt = 0;
		for (int i = 1; i <= n; i++) {
			int sum = 0;
			for (int j = i; j <= n; j++) {
				sum = sum + j;
				if (sum >= n) {
					if (sum == n)
						cnt++;
					break;
				}
			}
		}
		return cnt;
	}
}
