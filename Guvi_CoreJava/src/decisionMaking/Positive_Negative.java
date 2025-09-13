package decisionMaking;

import java.util.Scanner;

public class Positive_Negative {
	public static void main(String[] args)
	{
		int n;
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter any number");
		n=sc.nextInt();
		if(n>0)
		{
			System.out.println(n+" is positive");
		}
		else if (n==0){
			System.out.println("The Given number is Zero");
		}
		
	else
		{
			System.out.println(n+" is negative");
		}
		
	}}
