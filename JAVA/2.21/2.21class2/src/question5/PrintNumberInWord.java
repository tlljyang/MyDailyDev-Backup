package question5;
import java.util.Scanner;
public class PrintNumberInWord {
    public static void main(String[] args) 
    {
       System.out.print("Input an integer: ");
        Scanner input = new Scanner(System.in);
        int num = input.nextInt();
        switch (num)
        {
            case 0:
                System.out.println("ZERO");
                break;
            case 1:
                System.out.println("ONE");
                break;
            case 2:
                System.out.println("TWO");
                break;
            case 3:
                System.out.println("THREE");
                break;
            case 4:
                System.out.println("FOUR");
                break;
            case 5:
                System.out.println("FIVE");
                break;
            case 6:
                System.out.println("SIX");
                break;
            case 7:
                System.out.println("SEVEN");
                break;
            case 8:
                System.out.println("EIGHT");
                break;
            case 9:
                System.out.println("NINE");
                break;
            default:
                System.out.println("OTHER");            
                break;
        }
        if(num==1)
            System.out.println("ONE");
        else if(num==2)
            System.out.println("TWO");
        else if(num==3)
            System.out.println("THREE");
        else if(num==4)
            System.out.println("FOUR");
        else if(num==5)
            System.out.println("FIVE");
        else if(num==6)
            System.out.println("SIX");
        else if(num==7)
            System.out.println("SEVEN");
        else if(num==8)
            System.out.println("EIGHT");
        else if(num==9)
            System.out.println("NINE");
        else if(num==0)
            System.out.println("ZERO");
        else
            System.out.println("OTHER");
    }
}
