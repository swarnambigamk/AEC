package decisionMaking;

import java.util.Scanner;

public class GradeCalculator {

	public static void main(String[] args) {
		int marks;
		Scanner sc=new Scanner(System.in);
		System.out.println
		  ("Enter marks less than 100");
		marks=sc.nextInt();
		if(marks>=90)		
			System.out.println("A grade");
		else if((marks>=80)&&(marks<=89))
		  System.out.println("B grade");
		else if((marks>=70)&&(marks<=79))
			  System.out.println("C grade");
		else
			System.out.println("Fail grade");
	}

}
