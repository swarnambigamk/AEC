package looping_Prac;

import java.util.Scanner;

public class FactorialRec {
	public static int fact(int n1)
	{
		if((n1==0)||(n1==1))
				return 1;
		else
			return n1*fact(n1-1);
				
	}
	public static void main(String[] args) {
		int n,f=1;
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter n");
		n=sc.nextInt();
				
		f=fact(n);
	}

}
