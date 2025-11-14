package question2;
import java.util.Scanner;
public class SumOfDigits 
{
    public static void main(String[] args) 
    {
        System.out.print("Input an integer between 0 and 1000: ");
        Scanner num = new Scanner(System.in);
        int input = num.nextInt();
        int cache = input, sum = 0;
        while (cache > 0) 
        {
            sum += cache % 10;
            cache /= 10;
        }
        System.out.println(" The sum of all digits in " + input + " is " + sum);
    }

}
