package PasswordGenerator;
import java.util.Random;

public class SimplePasswordGenerator extends The_abstract_base {
	private  Random rand;
	private String characters = "abcdefghijklmnopqrstuvwxyz";
	
	public SimplePasswordGenerator() {
		this.length = 10 ;
		this.rand = new Random();
	}
	
	@Override
	public String generatePassword() {
		String password = "";
		
		for (int i = 0 ; i < length ; i++) {
			//randomize the index chosen of the characters field.
			int index = rand.nextInt(characters.length());
			
			//appends the character that is at said index.
			password += characters.charAt(index);
		}
		return password;
		
	}

}
