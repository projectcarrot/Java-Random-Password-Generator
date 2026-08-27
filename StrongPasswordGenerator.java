package PasswordGenerator;
import java.util.Random;

public class StrongPasswordGenerator extends The_abstract_base {
	
	private String lowercase = "abcdefghijklmnopqrstuvwxyz";
	private String uppercase = "ABCDEFGHIJKLMNOPQRSTUVWXYZ";
	private String number = "0123456789";
	private String symbols = "!@#$%^&*()";
	private Random rand;
	
	public StrongPasswordGenerator(int length) {
		this.length = length;
		this.rand = new Random();
	}
	
	@Override
	public String generatePassword() {
		
		String allcharacterset = lowercase + uppercase + number + symbols;
		
		String password = "";
		
		for (int i = 0 ; i < length ; i ++) {
			//randomize the index chosen of the allcharacterset field.
			int index = rand.nextInt(allcharacterset.length());
			
			//appends the character that is at said index.
			password += allcharacterset.charAt(index);
			
		}
		
		return password ;
		
		
	}

}
