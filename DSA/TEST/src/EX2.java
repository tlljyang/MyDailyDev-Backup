/*Add some comments by yourself*/
import java.util.Scanner;
public class EX2 {
    public static String binaryForm(int n) {
        if (n==0) {
            return "0";//base case
        }
        else if (n==1) {
            return "1";//base case
        }else {
            return binaryForm(n/2)+(n%2);//recursive call to binaryForm function
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);//create a scanner object
        int n = sc.nextInt();//input from keyboard
        System.out.println(binaryForm(n)); //n is the input from keyboard
    }

}
