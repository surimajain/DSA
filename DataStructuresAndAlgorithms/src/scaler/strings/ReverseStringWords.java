package scaler.strings;

public class ReverseStringWords {
	public static void main(String[] args) {
		String A = "Hello World";
		System.out.println(solve(A));
		
	}
	private static String solve(String A) {
		StringBuilder result=new StringBuilder();
		String[] str=A.split(" ");
		for(int i=str.length-1;i>=0;i--)
		{
			result.append(str[i]);
			if(i!=0)
			{
				result.append(" ");
			}
		}

		return result.toString();

	}

}
