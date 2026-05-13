package scaler.strings;

class Isalnum {
	public static int isalnum(char[] A) {
		for(int i=0;i<A.length;i++)
		{
			char ch=A[i];
			if((ch>='a' && ch<='z') || (ch>='A' && ch<='Z') || (ch>='0' && ch<='9'))
			{
				continue;
			}
			else
			{
				return 0;
			}
		}
		return 1;
	}
/*You are given a function isalpha() consisting of a character array A.
Return 1 if all the characters of a character array are alphanumeric 
(a-z, A-Z, and 0-9) else, return 0.*/
public static void main(String[] args) {
		String A = "Abc12";
		System.out.println(isalnum(A));
	}

}
