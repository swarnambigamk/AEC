package arrayPrac;

import java.util.Arrays;

public class SubArrayAum {
	public static int countSubArray(int[]num1,int k1)
	{
		int len=num1.length;
		int count=0;
		System.out.println(Arrays.toString(num1));
		int tot=0;
		for(int i=0;i<len;i++)		{
			tot=0;
			for(int j=i;j<len;j++){
				tot=tot+num1[j];
				if(tot==k1)
				{				
					count=count+1;
					//System.out.println(count);
				}
			}
		}
		return count;
	}
	public static void main(String[] args) {
		int num[]= {1,2,3,4,1};
		int k=5,c;
		 c=countSubArray(num,k);
		 System.out.println("Number of subarrays with sum k="+c);

	}

}
