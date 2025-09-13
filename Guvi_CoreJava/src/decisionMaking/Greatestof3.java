package decisionMaking;

package decisionMaking;

import java.util.Scanner;

public class Greatestof3 {
	public static void main(String[] args) {
		int a,b,c;
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter a,b,c");
		a=sc.nextInt();
		b=sc.nextInt();
		c=sc.nextInt();
		if((a>b)&&(a>c)){					
				System.out.println("a="+a+" is greatest");			
		}
		else if(b>c)
			   System.out.println("b="+b+" is greatest");
			 
			 else 
				 System.out.println("c is greatest");		 
	}
}
