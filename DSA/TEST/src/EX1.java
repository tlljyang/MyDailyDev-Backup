import java.util.Scanner;

public class EX1 {
    public static int reverseForm(int n) {
        if(n == 0) {
            return 0;
        }
        if(n < 0) {
            return -reverseForm(-n);
        }
        if (n < 10) {
            return n;
        }
        //n >= 10, recursively reverse the digits of n
        int last = n % 10;// get the last digit of n
        int tmp = n / 10;// remove the last digit of n
        int Rtmp = reverseForm(tmp);// recursively reverse the remaining digits of n
        int num = (int) Math.log10(tmp) + 1;// get the number of digits of n
        return last * (int) Math.pow(10, num) + Rtmp;// combine the last digit and the reversed remaining digits
    }

    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        int n = s.nextInt();
        System.out.println(reverseForm(n));
        s.close();
    }
}
