package searchingPrac;

public class LinearSearch {
	public static int lin_search(int num[],int key1)
	{
		for (int i=0;i<num.length;i++) {
			if(num[i]==key1)
			{
				return i;}
		}
		return -1;
	}
	public static void main(String[] args) {
		int[] numbers= {2, 6, 8, 12, 15, 20};
		int key=150;
		int pos= lin_search(numbers,key);
		System.out.println("position="+pos);

	}

}
