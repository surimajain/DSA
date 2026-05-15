package scaler.strings;

public class ReverseString {
	public static void main(String[] args) {
		String A = "Scaler";
		System.out.println(solve(A));
	}
	private  static String solve(String A) {
		StringBuilder result=new StringBuilder();
		for(int i=A.length()-1;i>=0;i--)
		{
			result.append(A.charAt(i));
		}
		return result.toString();
	}

}
