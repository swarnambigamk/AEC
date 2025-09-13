package stringPrac;

public class Stringrev {
	public static void main(String[] args) {
		String str="Coding123",rev_str;
		char[] chars=str.toCharArray();
		int n=str.length();
		int start=0;
		int end=n-1;
		while(start<end){
			if(!Character.isLetter(chars[start])){
				start++;}
			else if(!Character.isLetter(chars[end]))
			{
				end--;}
			else
			{
				char temp=chars[start];
				chars[start]=chars[end];
				chars[end]=temp;
				start++;
				end--;
			}
			
		}
		rev_str=new String(chars);
		System.out.println("Original String="+str);
		System.out.println("Reversed String="+rev_str);
	}

}
