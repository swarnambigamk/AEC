package stringPrac;

public class ReverseStrings {
    public static String reverseString(String str) {
        char[] chars = str.toCharArray();
        int start = 0;
        int end = chars.length - 1;
        
        while (start < end) {
            if (!Character.isLetter(chars[start])) {
                start++;
            } else if (!Character.isLetter(chars[end])) {
                end--;
            } else {
                char temp = chars[start];
                chars[start] = chars[end];
                chars[end] = temp;
                start++;
                end--;
            }
        }
        
        return new String(chars);
    }

    public static void main(String[] args) {
        String N = "a@bcd$efg";
        String reversedN = reverseString(N);
        System.out.println("Original string: " + N);
        System.out.println("Reversed string: " + reversedN);
    }
}
