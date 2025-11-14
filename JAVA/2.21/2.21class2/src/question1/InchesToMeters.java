package question1;
import java.util.Scanner;
public class InchesToMeters 
{
    public static void main(String[] args)
    {
        System.out.print("Input a value for inches: ");
        Scanner input = new Scanner(System.in);
        double inch = input.nextDouble();
        double meter = inch * 0.0254;
        System.out.println(inch + " inches is " + meter + " meters.");
    }
}
