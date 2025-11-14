import java.util.Scanner;
public class T2 {
    public static int GCD(int x, int y) {
        if (y == 0) {
            return x;// base case
        }
        return GCD(y, x % y);// recursive call
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);// creating scanner object
        int x = sc.nextInt();
        int y = sc.nextInt();// taking inputs from keyboard
        if (x <= 0 || y <= 0){
            System.out.println("invalid input");
        }else{
            System.out.println(GCD(x, y)); // x, y are the inputs from keyboard
        }
        sc.close();// closing scanner object
    }
}
