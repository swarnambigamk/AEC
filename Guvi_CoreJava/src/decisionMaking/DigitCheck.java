package decisionMaking;

import java.util.Scanner;

public class DigitCheck {
	public static void main(String[] args)
	{
		int n;
		Scanner sc=new Scanner(System.in);
		System.out.println("enter positive  value for n ");
		n=sc.nextInt();
		if(n<10)
		{
			System.out.println("single digit");
		}
		else if(n<100)
		{
			System.out.println("two digit");
		}
		else if(n<1000)
		{
			System.out.println("3 digit");
		}
		else 
			System.out.println("not in range");
	}
}
