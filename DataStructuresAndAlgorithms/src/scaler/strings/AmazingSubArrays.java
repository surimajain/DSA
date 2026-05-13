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
		char[] ch = A.toCharArray();
		int count = 0;
		for (int i = 0; i < ch.length; i++) {
			if (ch[i] == 'a' || ch[i] == 'e' || ch[i] == 'i' || ch[i] == 'o' || ch[i] == 'u' || ch[i] == 'A'
					|| ch[i] == 'E' || ch[i] == 'I' || ch[i] == 'O' || ch[i] == 'U') {
				count += (ch.length - i);
			}
		}
		return count;
	}
}
