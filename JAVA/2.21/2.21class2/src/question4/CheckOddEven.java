package question4;
import java.util.Scanner;
public class CheckOddEven 
{
    public static void main(String[] args) 
    {
        System.out.print("Input an integer: ");
        Scanner input = new Scanner(System.in);
        int Number = input.nextInt();
        if(Number % 2 == 0)  
            System.out.println("Even Number");
        else
            System.out.println("Odd Number");
        System.out.println("BYE!");
    }
}
