//Haim Galata:206450397//

// This program demonstrates the use of two functions:
// - contains: checks if a given string contains a specific character starting from a specified index
// - removeDuplicates: removes duplicate characters from a string
import java.util.Scanner;

public class Ex_2 {
	// Define a Scanner object as a static field of the class
	public static Scanner input = new Scanner(System.in);

	public static void main(String[] args) {
		// Ex_2.a
		System.out.println("Please enter: \nstring.\nIndex.\nchar.");// Prompt the user to enter a string, an index, and a character
		String str = input.nextLine();
		int index = input.nextInt();
		char ch = input.next().charAt(0);
		if ("".equals(str) || index < 0 || index > str.length() - 1)// Checking if the inputs are correct
			System.out.println("Error input!");
		else {
			System.out.println("The answer is: " + contains(str, index, ch));// Call the contains function with user  input and print the result
			input.nextLine();// Clear the newline character left in the input buffer and prompt the user to enter a string
			// Ex_2.b
			System.out.println("Enter a string:");
			System.out.println("The new string is: " + removeDuplicates(input.nextLine()));// Call the removeDuplicates  function with user input  and print the result
			input.close();// Close the Scanner object
		}
		input.close();
	}
	// Ex_2.a Function to check if a string contains a character at a specific index or later
	public static boolean contains(String str, int start, char ch) {
		for (int i = start; i < str.length(); i++)// Iterate over the string starting from the specified index
			if (ch == str.charAt(i)) // If the character at the current index matches the given character, return true
				return true;
		return false; // If the character is not found, return false
	}
	// Ex_2.b Function to remove duplicate characters from a string
	public static String removeDuplicates(String str) {
		String newStr = "";// Initialize an empty string to store the result
		for (int i = 0; i < str.length(); i++) { // Iterate over the input string
			if (contains(str, i + 1, str.charAt(i)) == false)// Check if the current character is not a duplicate
				newStr += str.charAt(i); // If it's not a duplicate, add it to the new string
		}
		return newStr;// Return the new string without duplicate characters
	}
}