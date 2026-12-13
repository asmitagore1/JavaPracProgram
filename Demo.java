import java.util.*;
public class Demo 
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter sub1 :");
        int a = sc.nextInt();
        System.out.println("Enter sub2 :");
        int b = sc.nextInt();
        System.out.println("Enter sub3 :");
        int c = sc.nextInt();
        System.out.println("Enter sub4 :");
        int d = sc.nextInt();
        System.out.println("Enter sub5 :");
        int e = sc.nextInt();
        
        double totalmarks = a + b + c + d + e;
        System.out.println("Total Marks :"+totalmarks);

        double average = totalmarks / 5 ;
        System.out.println("Average :"+average);
        
        double percentage = (totalmarks/500) * 100;
        System.out.println("Percentage :"+percentage);
    }
    
}
