package Day1;

//Q2. Accept a start number from user and end number from user. Print all  odd 
//number between start and end number. [ Two Answer]

public class Question2 {

	public static void main(String[] args) {

		oddPrinter(3, 20);

	}

	private static void oddPrinter(int s, int e) {

		boolean b = isOdd(s);

		if (b == false)
			s += 1;

		for (int i = s; i <= e; i = i + 2) {
			System.out.println(i);
		}

	}

	private static boolean isOdd(int no) {

		return no % 2 != 0;
	}

}
