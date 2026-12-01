package interview.prep.string;

class VowelsSolution {

	void countVowelsV(String s) {
		if (s == null) {
			System.out.println("Vowels: 0, Consonants: 0");
			return;
		}
		s = s.replaceAll("[^A-Za-z]", "");
		int count = 0;
		for (int i = 0; i < s.length(); i++) {

			if ("aeiou".contains(String.valueOf(s.charAt(i)))) {
				count++;
			}

		}
		System.out.println("vowels : " + count + " consonents : " + Math.subtractExact(s.length(), count) + "length : "
				+ s.length() + s);
	}

	void countVowels(String s) {
		if (s == null) {
			System.out.println("Vowels: 0, Consonants: 0");
			return;
		}

		String letters = s.replaceAll("[^A-Za-z]", ""); // keep letters only
		int vowels = letters.replaceAll("[^aeiouAEIOU]", "").length(); // keep vowels only
		int consonants = letters.length() - vowels;

		System.out.println("Vowels: " + vowels + ", Consonants: " + consonants);

	}

	static void countVowelsV2(String s) {
		if (s == null) {
			System.out.println("Vowels: 0, Consonants: 0");
			return;
		}

		int vowels = 0, consonants = 0;
		for (char ch : s.toLowerCase().toCharArray()) {
			if (!Character.isLetter(ch))
				continue; // skip digits, spaces, punctuation
			if ("aeiou".indexOf(ch) >= 0)
				vowels++;
			else
				consonants++;
		}
		System.out.println("Vowels: " + vowels + ", Consonants: " + consonants);
	}
}

public class Vowels {

	public static void main(String[] args) {
		VowelsSolution sol = new VowelsSolution();

		sol.countVowels("Hello World");
		sol.countVowels("Java 21!");
		sol.countVowels("");
		sol.countVowels("AEIOU aeiou");

//		countVowels("Hello World")      ->  Vowels: 3, Consonants: 7
//		countVowels("Java 21!")         ->  Vowels: 2, Consonants: 2
//		countVowels("")                 ->  Vowels: 0, Consonants: 0
//		countVowels("AEIOU aeiou")      ->  Vowels: 10, Consonants: 0

	}
}
