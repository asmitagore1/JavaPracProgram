//2.Write a program to accept the selling price and cost price and find the profit or loss.

import java.util.Scanner;

public class ProfitLoss 
{
    public static void main(String[] args) 
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a Cost Price:");
        int cp = sc.nextInt();
        System.out.println("Enter a Selling Price:");
        int sp = sc.nextInt();

        if (sp > cp)
       {
        double profit = sp - cp;
        System.out.println("Profit = " + profit);
        }
       else if(sp < cp) 
       {
        double loss = cp - sp;
        System.out.print("Loss = " + loss);
       }
       else{
        System.out.print("No loss No Profit");
       }
        
    }
    
}
