package arrayPrac;

public class MaximumSales {

	public static void main(String[] args) {
		int[] sales= {120, 340, 560, 230, 999};
		int max_sale=Integer.MIN_VALUE;
		int min_sale=Integer.MAX_VALUE;
		for (int i = 0; i < sales.length; i++) {
			if(sales[i]<min_sale)
			{
				min_sale=sales[i];
			}
		}
		System.out.println("min sale="+min_sale);

	}

}
