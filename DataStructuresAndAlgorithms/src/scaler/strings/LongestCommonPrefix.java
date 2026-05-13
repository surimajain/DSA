package scaler.strings;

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
