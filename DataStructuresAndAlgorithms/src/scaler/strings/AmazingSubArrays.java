package scaler.strings;

public class AmazingSubArrays {
	public static void main(String[] args) {
		String A = "ABEC";
		System.out.println(solve(A));
	}

	/*
	 * You are given a string S, and you have to find all the amazing substrings of
	 * S.
	 * An amazing Substring is one that starts with a vowel (a, e, i, o, u, A, E, I,
	 * O, U).
	 */

	public static int solve(String A) {	
		int count = 0;
		for (int i = 0; i < A.length(); i++) {
			char ch = A.charAt(i);
			if (ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u' || ch == 'A' || ch == 'E'
					|| ch == 'I' || ch == 'O' || ch == 'U') {
				count += A.length() - i;
			}
		}
		return count % 10003;
	}
}
