package scaler.strings;

public class LongestPalindromeString {
	public static void main(String[] args) {
		String A = "abccbd";
		System.out.println(longestPalindrome(A));
	}
	//Solution 1: Using StringBuilder
	public static String longestPalindromeStringBuilder(String A) {
		String result="";
		for(int i=0;i<A.length();i++)
		{
			for(int j=i+1;j<=A.length();j++)
			{
				String str=A.substring(i, j);
				if(str.equals(new StringBuilder(str).reverse().toString()))
				{
					if(result.length()<str.length())
					{
						result=str;
					}
				}
			}
		}
		return result;
	}
	//Solution 2: Using Expand Around Center
	private static int expand(char s[], int c1, int c2) {
        int n = s.length;
        while (c1 >= 0 && c2 < n && s[c1] == s[c2]) {
            c1--;
            c2++;
        }
        // Returns the length of the palindrome found
        return c2 - c1 - 1;
    }
	// The main function to find the longest palindromic substring
    public static String longestPalindrome(String A) {
        if (A == null || A.length() < 1) return "";
        
        char s[] = A.toCharArray();
        int n = s.length;
        int start = 0;
        int maxLen = 0;

        for (int i = 0; i < n; i++) {
            // Case 1: Odd length palindrome (center is a character)
            int len1 = expand(s, i, i);
            if (len1 > maxLen) {
                maxLen = len1;
                start = i - (len1 / 2);
            }

            // Case 2: Even length palindrome (center is between characters)
            int len2 = expand(s, i, i + 1);
            if (len2 > maxLen) {
                maxLen = len2;
                start = i - (len2 / 2) + 1;
            }
        }
        
        return A.substring(start, start + maxLen);
    }

}
