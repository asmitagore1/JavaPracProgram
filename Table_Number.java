import java.util.*;
public class Table_Number 
{
    public static void main(String[] args) 
    {
        Scanner scan = new Scanner(System.in);
        System.out.println("Enter a Number:");
        int num = scan.nextInt();

        for(int i = 0; i <= 10 ; i++)
        {
            System.out.println(num + " * " + i +" = "+ (num * i));
        }
        
    }
    
}
