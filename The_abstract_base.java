package PasswordGenerator;

public abstract class The_abstract_base {
	
	protected int length;
	
	public abstract String generatePassword();
	
	public String crackability(int charsetSize) {
		double possibleCombinations = Math.pow(charsetSize, length);
		String outcome = "";
//		System.out.println("Your password has about "+ possibleCombinations + " possible combinations.\n");
		outcome += "Your password has about "+ possibleCombinations + " possible combinations.\n";

		if (possibleCombinations < 1e6) {
//			System.out.println("Very weak (easily crackable)\n");
			outcome += "Very weak (easily crackable)\n";
		}
		else if (possibleCombinations < 1e9) {
//			System.out.println("Weak (moderately crackable)\n");
			outcome += "Weak (moderately crackable)\n";
		}
		else if (possibleCombinations < 1e12) {
//			System.out.println("Strong (hard to crack)\n");
			outcome += "Strong (hard to crack)\n";
		}
		else {
//			System.out.println("Very Strong (extremely hard to crack)\n");
			outcome += "Very Strong (extremely hard to crack)\n";
		}
		return outcome;
	}

}