//Write a Java program to print the cube of a given number.
import  java.util.*;
public class CubeDemo 
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number:");
        int a = sc.nextInt();

        int cube = a * a * a;
        System.out.print("Cube :" +cube);
        
    }
    
}
