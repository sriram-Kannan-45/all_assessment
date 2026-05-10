package q4;

import java.util.Scanner;

public class Main {

	public static void main(String[] args) 
	
	{
		// TODO Auto-generated method stub
		
		Scanner sc = new Scanner(System.in);
		
        ProductMetods productMetods = new ProductMetods();
        
        productMetods.bindingData();
        
        while (true)
        {
        	System.out.print("1. Sort by product id\n2. List of mobiles with price greater than 40000\n3. Exit\nEnter the option for sorting : ");
        	
        	int choice = sc.nextInt();
        	sc.nextLine();
        	
			if (choice == 1) 
			{
				productMetods.sortById();
				
			} 
			
			else if (choice == 2) 
			
			{
				productMetods.listMobiles();	
			} 
			
			else if (choice == 3) 
			{
				System.out.println("Thank you!!");
				break;
			}

			else
			{
				System.out.println("Invalid choice. Please try again.");
			}
        }
	}

}
