package looping_Prac;

import java.util.Scanner;
//Right-Angled Triangle
public class Pattern1 {
	public static void main(String[] args) {
		int n,i,j;
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter n");
		n=sc.nextInt();
		for(i=1;i<=n;i++)//row
		{
			for(j=1;j<=i;j++)//column
			{
				System.out.print("*");
			}
			System.out.println();//next row starts in a new line
		}
		

	}

}
