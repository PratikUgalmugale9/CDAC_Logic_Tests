package Day1;

//Q3. Accept a number from user and check if it is palindrome number or not eg 
//(121)

public class Question3 {

	public static void main(String[] args) {

		System.out.println(palindromeChecker(121));;

	}

	private static boolean palindromeChecker(int no) {

		int r, n, rev = 0;
		n = no;
		while (no != 0)
		{
			r = no % 10;
			rev = rev * 10 + r;
			no = no / 10;
		}
		if(rev==n)
			return true;
		return false;

	}

}
