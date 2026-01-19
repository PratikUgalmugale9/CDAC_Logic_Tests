package Day1;

import java.util.Scanner;

//Q1. Accept a number from user - if it is divisible by 3 print “fun” , if it is divisible 
//by 7 print “buzz” 
//and if it is divisible by both(3,7) print “fun -buzz” . [ Two answer]

public class Question1 {

	public static void main(String[] args) {

		int no;
		Scanner sc = new Scanner(System.in);

		System.out.println("Enter a Number");
		no = sc.nextInt();

//		if (no % 3 == 0 && no % 7 == 0)
//			System.out.println("fun -buzz");
//		else if (no % 3 == 0)
//			System.out.println("fun");
//		else if (no % 7 == 0)
//			System.out.println("buzz");
//		else
//			System.out.println("Not divisible by 3 and 7 ");
		
		//OR
		
		if(no%3==0)
			System.out.println("fun");
		if (no % 7 == 0)
			System.out.println("buzz");

	}

}
