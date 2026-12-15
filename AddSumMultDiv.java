import java.util.*;
public class AddSumMultDiv 
{
    public static void main(String[] args) 
    {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a first Number:");
        int first = sc.nextInt();
        System.out.print("Enter a second Number:");
        int second = sc.nextInt();

        int addition = first + second;
        System.out.println("Addition :" +addition);
        
        int substraction = first - second;
        System.out.println("Substraction:"+substraction);
        
        int mult = first * second;
        System.out.println("Multiplication :"+mult);
        
        if(second != 0){
        int div = first / second;
        System.out.println("Division :"+div);
        }
        
    }
    
}
