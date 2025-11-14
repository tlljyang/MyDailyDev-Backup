package question3;
import java.util.Scanner;
public class CheckPassFail 
{
    public static void main(String[] args) 
    {
        System.out.print("Input an integer: ");
        Scanner input = new Scanner(System.in);
        int mark = input.nextInt();
        if(mark >= 50)  
            System.out.println("PASS");
        else
            System.out.println("FAIL");
        System.out.println("DONE");
    }
}

