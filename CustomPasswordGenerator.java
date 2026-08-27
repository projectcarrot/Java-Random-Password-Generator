package PasswordGenerator;
import java.util.Random;

public class CustomPasswordGenerator extends The_abstract_base {
	
	private boolean useNumbers;
	private boolean useUppercase;
	private boolean useLowercase;
	private boolean useSymbols;
	private String lowercase = "abcdefghijklmnopqrstuvwxyz";
	private String uppercase = "ABCDEFGHIJKLMNOPQRSTUVWXYZ";
	private String number = "0123456789";
	private String symbols = "!@#$%^&*";
	private Random rand;
	
	public CustomPasswordGenerator(int length) {
		this.length = length;
		this.rand = new Random();
	}
	
	public void checkOptions(boolean useNumbers, boolean useUppercase,
			                 boolean useLowercase, boolean useSymbols) {
		this.useNumbers = useNumbers;
		this.useUppercase = useUppercase;
		this.useLowercase = useLowercase;
		this.useSymbols = useSymbols;
	}
	
	public int calculatePoolsize() {
		int poolSize = 0;
		if (useNumbers) poolSize += number.length();
		if (useUppercase) poolSize += uppercase.length();
		if (useLowercase) poolSize += lowercase.length();
		if (useSymbols) poolSize += symbols.length();
		
		if (poolSize == 0) {
			poolSize = lowercase.length();
		}
		return poolSize;
		
	}
	
	@Override
	public String generatePassword() {

		String pool = "";
		if (useNumbers) {
			pool += number;
			
		}
		if (useUppercase) {
			pool += uppercase;
			
		}
		if (useLowercase) {
			pool += lowercase;
		}
		if (useSymbols) {
			pool += symbols;
			
		}
		
		if (pool.isEmpty()){
			System.out.println("No options selected ! Defaulting to lowercase letters");
			pool += lowercase;
			crackability(26);
		}
		
		String password = "";
		
		for (int i = 0 ; i < length ; i++) {
			//randomize the index chosen of the pools field.
			int index = rand.nextInt(pool.length());
			
			//appends the character that is at said index.
			password += pool.charAt(index);
		}
		
		int poolSize = calculatePoolsize();
		
		System.out.println("Generated Password: " + password + "\n");
		String outcome = crackability(poolSize);
		System.out.println(outcome);
		
		return password;
		
	}
	

}

