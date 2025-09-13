package stringPrac;

public class ContinuosSubstrings {
    public static int countContiguousSubstrings(int N, String S) {
        int count = 0;

        // Loop through each character in the string
        for (int i = 0; i < N; i++) {
            char startChar = S.charAt(i);

            // Check if the starting and ending characters are the same
            for (int j = i; j < N; j++) {
                char endChar = S.charAt(j);

                if (startChar == endChar) {
                    count++;
                }
            }
        }

        return count;
    }

    public static void main(String[] args) {
        int N ;
        String S = "abacaba";
        N=S.length();
        int count = countContiguousSubstrings(N, S);
        System.out.println("Count of contiguous substrings: " + count);
    }
}