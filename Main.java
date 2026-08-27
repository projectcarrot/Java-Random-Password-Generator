package PasswordGenerator;

import java.util.Scanner;

public class Main {

	public static void main(String[] args) {

		Scanner scanner = new Scanner(System.in);
		System.out.println("Welcome To Our Password Generator \n");
		
		boolean looping = true;
		
		while (looping) {
		    System.out.println("Which generator type would you like to use ?\n");
		    System.out.println(" A) Normal Password Generator");
		    System.out.println(" B) Strong Password Generator");
		    System.out.println(" C) Custom Password Generator\n");
		    System.out.println("==============================");		
			System.out.println();
		    System.out.print("Enter Your Choice : ");
		    String input = scanner.nextLine();
		    System.out.println();
		    
			if (input.equalsIgnoreCase("a")) {
				
				SimplePasswordGenerator simple = new SimplePasswordGenerator();
				String password = simple.generatePassword();
				System.out.println("Generated Password : " + password + "\n");
				String outcome = simple.crackability(26);
				System.out.println(outcome);        
				
				
			}
			else if (input.equalsIgnoreCase("b")) {
				
				System.out.print("Enter desired password length: ");
				int length = scanner.nextInt();
				scanner.nextLine();
				System.out.println();
				
				StrongPasswordGenerator strong = new StrongPasswordGenerator(length);
				String password = strong.generatePassword();
				System.out.println("Generated Password : " + password + "\n");
				String outcome = strong.crackability(26 + 26 + 10 + 10);
				System.out.println(outcome);
				
				
				
			}
			else if (input.equalsIgnoreCase("c")) {
				
				System.out.print("Enter desired password length: ");
				int length = scanner.nextInt();
				scanner.nextLine();
				System.out.println();
				
				CustomPasswordGenerator custom = new CustomPasswordGenerator(length);
				custom.generatePassword();
				
				
			}
			else {
				System.out.println("Please enter only a , b or c");
			}
			
			String again = "";
		
			while (true) {
			   System.out.print("Do you want to generate another password ? (Y/N): ");
		       again = scanner.nextLine();
			   if (again.equalsIgnoreCase("y") || (again.equalsIgnoreCase("n"))) {
				     break ;
			}
			      System.out.println("Invalid input ! Please enter just y or no.");
			}
			
			if(again.equalsIgnoreCase("n")) {
				 System.out.println();
				 System.out.println("Exiting...Goodbye");
				 looping = false;
			}
		}
		scanner.close();
	}
}

