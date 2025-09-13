package decisionMaking;
import java.util.Scanner;

public class NumberCheckVariant {
    // Function to check if a number is prime
    static boolean isPrime(int num) {
        if (num <= 1) return false;
        for (int i = 2; i <= Math.sqrt(num); i++) {
            if (num % i == 0) return false;
        }
        return true;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Taking 5 numbers as input
        System.out.println("Enter 5 numbers:");
        int first = sc.nextInt();
        int second = sc.nextInt();
        int third = sc.nextInt();
        int fourth = sc.nextInt();
        int fifth = sc.nextInt();

        // Checking conditions
        System.out.println("First number is even " + (first % 2 == 0 ? "✔" : "✘"));
        System.out.println("Second number is odd " + (second % 2 != 0 ? "✔" : "✘"));
        System.out.println("Third number is divisible by 3 " + (third % 3 == 0 ? "✔" : "✘"));
        System.out.println("Fourth number is divisible by 5 " + (fourth % 5 == 0 ? "✔" : "✘"));
        System.out.println("Fifth number is prime " + (isPrime(fifth) ? "✔" : "✘"));

        sc.close();
    }
}
