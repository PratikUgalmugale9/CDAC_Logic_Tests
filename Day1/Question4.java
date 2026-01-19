package Day1;

//Q4. Accept a term  from user and print Fibonacci series. 

public class Question4 {

	public static void main(String[] args) {
		
		fiboSeries(7);

	}
	private static void fiboSeries(int s) {

		int a,b,c;
		a=0;
		b=1;
		
		System.out.print(a+" "+b);
		
		if(s>2)
		{
			for(int i=1;i<=s-2;i++)
			{
				c=a+b;
				System.out.print(" "+c);
				a=b;
				b=c;
			}
		}
		
	}

}
