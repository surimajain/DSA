package scaler.strings;

/*Given the array of strings A, you need to find the longest string S, 
 * which is the prefix of ALL the strings in the array.
 * The longest common prefix for a pair of strings S1 and S2 is the 
 * longest string S which is the prefix of both S1 and S2.
 * Example: the longest common prefix of "abcdefgh" and "abcefgh" is "abc".*/

public class LongestCommonPrefix {
	public static void main(String[] args) {
		String[] A = {"abcd","aze"};
		System.out.println(longestCommonPrefix(A));
	}
    public static String longestCommonPrefix(String[] A) {
        String str=A[0];
        for(int i=0;i<A.length;i++)
        {
            if(A[i].length()<str.length())
            {
                str=A[i];
            }            
        }
        for(int i=0;i<A.length;i++)
        {
            if(A[i].substring(0, str.length()).equals(str))
			{
				continue;
			}
			else
			{
				str=str.substring(0, str.length()-1);
				i--;
			}
        }
        System.out.println(str);
        return str;
    }

}
