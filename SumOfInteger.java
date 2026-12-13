//1.Write a program to find sum of two integers.
import java.util.Scanner;
public class SumOfInteger{
    public static void main(String[] args)
   {

      Scanner scan = new Scanner(System.in);
      System.out.println("Enter a first numbers:");
      int a = scan.nextInt();
      System.out.println("Enter a second numbers:");
      int b = scan.nextInt();

      int c = a + b;
      System.out.print("Sum :"+c);
        
    }
}