import java.util.*;
public class AreaOfCircle 
{
    public static void main(String[] args) 
    {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter a radius:");
        double r = sc.nextDouble();

        double area = 3.14 * r * r;
        System.out.print("Area is " +area);
        
        sc.close();
    }
    
}
