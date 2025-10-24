//Haim Galata:206450397//
import java.util.Scanner;

public class Ex_1 {

	public static void main(String[] args) {
		// Create a Scanner object to read input from the console
		Scanner input = new Scanner(System.in);
		// Prompt the user to enter a sentence
		System.out.print("Enter a sentence please: ");
		// Read the input sentence from the user
		String sentence = input.nextLine();
		// if the string is empty print command "Error input!"
		if (sentence.equals(""))
			System.out.println("Error input!");
		else {
			// Print a message indicating the action being performed
			String newString = removeWords(sentence);
			if (newString.equals(" "))
				System.out.println("input Error!");
			else
				System.out.println("the new sentence is :" + newString);
		}
		input.close();// close Scanner
	}
	// Ex_1
	// Function to remove words with all lower case characters
	public static String removeWords(String str) {
		// Split the string into an array of words based on spaces
		String[] arr = str.split(" ");
		// Initialize a new string to store the filtered words
		String newStr = " ";
		// Flag to indicate whether the word should be scanned or not
		boolean flag = true;
		// Iterate through all the words in the array
		for (int i = 0; i < arr.length; i++) {
			// Set the flag to true for each word
			flag = true;
			// Check each character in the word
			for (int j = 0; j < arr[i].length(); j++)
				// Check if the character is not lowerCase, if so, set flag to false
				if (!Character.isLowerCase(arr[i].charAt(j)) == flag)
					flag = false;
			// If the flag remains true, append the word to the new string
			if (flag)
				newStr += arr[i] + " ";
		}
		// Return the final string with filtered words
		return newStr;
	}
}
