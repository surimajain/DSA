package scaler.strings;

/*You are given a character string A having length N, 
 * consisting of only lowercase and uppercase latin letters.
You have to toggle case of each character of string A. 
For e.g 'A' is changed to 'a', 'e' is changed to 'E', etc.*/
public class ToggleCase {
	public static void main(String[] args) {
		String A = "Hello";
		System.out.println(toggleCase(A));
	}
	public static String toggleCase(String A) {
		StringBuilder result=new StringBuilder();
		for(int i=0;i<A.length();i++)
		{
			char ch=A.charAt(i);
			if(ch>='a' && ch<='z')
			{
				result.append((char)(ch-32));
			}
			else
			{
				result.append((char)(ch+32));
			}
		}
		return result.toString();

	}
}																									
