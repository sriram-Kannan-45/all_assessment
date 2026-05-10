package q2;
import java.util.Scanner;

public class QUESTION_2 

{
    public static void main(String[] args)
    
    {
        Scanner sc = new Scanner(System.in);
        
        System.out.print("ENTER THE STRING : ");
        String input = sc.nextLine();

        
        System.out.print("THE OUTPUT IS : ");
        if (input.length() >= 2)
        {
            System.out.println(input.substring(0, 2));
        } 
        else if (input.length() == 1) 
        {
            System.out.println(input + "@");
        } 
        else 
        {
            System.out.println("@@");
        }

        
    }
}