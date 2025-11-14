package question6;
public class TimeTable {
    public static void main(String[] args) 
    {
        System.out.println("*|1 2 3 4 5 6 7 8 9");
        System.out.println("---------------------------------------");
        for (int col = 1;col < 10;col++) 
        {
            System.out.print(col+"|");
            for (int row = 1; row <= 9; row++) 
                System.out.print(row*col+" ");
            System.out.println();
        }
    }
}