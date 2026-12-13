//). Write a Java program to swap two numbers without using a third variable.

import java.util.Scanner;

public class SwapNumberWithoutThird 
{
    public static void main(String[] args) 
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a First Number:");
        int a = sc.nextInt();

        System.out.println("Enter a Second Number:");
        int b = sc.nextInt();

        System.out.println("Before Swapping:");
        System.out.println("a = " + a);
        System.out.println("b = " + b);

        a = a + b;
        b = a - b;
        a = a - b;

        System.out.println("After Swapping:");
        System.out.println("a = " + a);
        System.out.println("b = " + b);

        sc.close();
    
        
    }
    
}
