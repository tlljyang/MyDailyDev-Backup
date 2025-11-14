import java.util.Scanner;// Importing Scanner class from java.util package
public class T1 {
    public static int factR(int n) {
        if (n <= 1) {
            return 1;// Base case
        } else {
            return n * factR(n - 1);
        }// Recursive function to calculate factorial of n
    }
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);// Creating Scanner object
        int n = scanner.nextInt();// Taking input from user
        System.out.println(factR(n));// Call the recursive function to calculate factorial of n
    }
}
