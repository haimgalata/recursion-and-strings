//Haim Galata:206450397//

//This program runs about seven recursive functions
import java.util.Scanner;

public class Ex_3 {

	public static void main(String[] args) {
		Scanner input = new Scanner(System.in);
		// Ex_3.a: Function 1:
		System.out.println("'arithmeticSeries' function:\nEnter a number and diff please:");
		System.out.println(arithmeticSeries(input.nextInt(), input.nextInt()));

		// Ex_3.b: Function 2:
		System.out.println("'evenDigits' function:\nEnter a number please:");
		float number = input.nextFloat();
		if (number % 1 != 0)
			System.out.println("Error input!");
		else {
			System.out.println("The result is: " + evenDigits((int) number));

			// Ex_3.c: Function 3:
			System.out.println("'printStringDigit' funftion:\nEnter a string plese:");
			String str1 = input.next();
			if (str1.equals(""))
				System.out.println("Error input!");
			else {
				printStringDigits(str1);

				// Ex_3.d: Function 4:
				System.out.println("\n'isIdentifier' function:\nEnter a string plese:");
				String str2 = input.next();
				if (str2.equals(""))
					System.out.println("Error input!");
				else {
					System.out.println(isIdentifier(input.nextLine()));

					// Ex_3.e: Function 5:
					System.out.println("'countNumber' function:");
					System.out.print("Enter size of array:\n");
						int[] array5 = new int[input.nextInt()];
						System.out.println("The array:");
						for (int i = 0; i < array5.length; i++)
							array5[i] = input.nextInt();
						System.out.print("Enter number to check:\n");
						int num = input.nextInt();
						System.out.print("The number of shows is: " + countNumber(array5, num, array5.length));

						// Ex_3.f: Function 6:
						System.out.println("\n'getEvenAndEven' function:");
						System.out.print("Enter size of array:\n");
						int[] array6 = new int[input.nextInt()];
						System.out.println("The array:");
						for (int j = 0; j < array6.length; j++)
							array6[j] = input.nextInt();
						System.out.print("\nThe sum of even place and even number is: " + getEvenAndEven(array6, array6.length));

						// Ex_3.g: Function 7:
						System.out.println("\n'isSortedArray' function:");
						System.out.print("Enter size of array:\n");
						int[] array7 = new int[input.nextInt()];
						System.out.println("The array:");
						for (int k = 0; k < array7.length; k++)
							array7[k] = input.nextInt();
						System.out.print("The array is: " + isSortedArray(array7, 0, ""));
				}
			}
		}
		input.close();//close Scanner
	}
	//Ex_3.a: This function to check if the digits of a number form an arithmetic series with a given common difference
	public static boolean arithmeticSeries(int number, int diff) {
		if (number < 10)// Base case: if the number has only one digit, return true
			return true;
		if ((number % 10 - (number / 10) % 10) == diff)// Check if the difference between the last two digits equals the given difference
			return arithmeticSeries(number / 10, diff); // Recursively check the remaining digits
		return false;// If the difference doesn't match, return false
	}
	//Ex_3.b: This function return a new number composed of only the even digits of the input number
	public static int evenDigits(int num) {
		if (num == 0) // Base case: if num is 0, return 0
			return 0;
		if (num % 10 % 2 == 0) // Check if the last digit of num is even
			num = evenDigits(num / 10);// If it is even, keep the digit and process the remaining digits
		return num % 10 + evenDigits(num / 10) * 10; // Return the new number with the even digits
	}
	//Ex_3.c: This function recursively prints all digits found in a given string
	public static void printStringDigits(String str) {
		if (str.equals(""))// Base case: if the string is empty, return (terminate recursion)
			return;
		if (Character.isDigit(str.charAt(str.length() - 1))) {// Check if the last character is a digit and print it
			System.out.print(str.charAt(str.length() - 1));
		}
		str = str.substring(0, str.length() - 1);// Remove the last character
		printStringDigits(str);// call the function recursively with the updated string
	}
	//Ex_3.d: This function checks if a given string is a valid identifier.
	public static boolean isIdentifier(String str) {
		if (str == "")// Base case: an empty string is considered a valid identifier
			return true;
		// Check if the first character is a letter and the last character is a letter, digit, underscore, or dollar sign.
	    // If it is, recursively call the function with the substring excluding the last character.
		if ( Character.isLetter(str.charAt(0)) && ( Character.isLetter(str.charAt(str.length()-1)) || Character.isDigit(str.charAt(str.length() - 1)) || str.charAt(str.length() - 1) == '_' || str.charAt(str.length() - 1) == '$' ) )
			return isIdentifier(str.substring(0, str.length() - 1));
		return false;
	}
	//Ex_3.e: Recursive function to count the number of occurrences of 'num' in 'arr'
	public static int countNumber(int[] arr, int num, int size) {
		if (size <= 0)// Base case: if the size reaches the end of the array, return 0
			return 0;
		if (arr[size - 1] == num) // If the current element is equal to 'num', increment the count and move to the next element
			return 1 + countNumber(arr, num, size - 1);
		else
			return countNumber(arr, num, size - 1);// If the current element is not equal to 'num', move to the next element
	}
	//Ex_3.f: This function is to sum all the elements in the array that are located at even indices and are themselves even numbers
	public static int getEvenAndEven(int[] arr, int size) {
		if(size==0)// Base case: if size is 0, return 0 as there are no elements to sum
			return 0;
		if((size-1)%2==0 && arr[size-1]%2==0)// Check if the index (size-1) is even and if the element at that index is even
			return arr[size-1] + getEvenAndEven(arr, size-1);// If both conditions are true, add the element to the sum and recursively call with updated size
		else 
			return getEvenAndEven(arr, size-1);// If either of the conditions is false, skip adding the element to the sum and recursively call with updated size
	}
	//Ex_3.g: This function checks if an array is sorted in a specified direction
	public static String isSortedArray(int[] arr,int index,String diriction) {
		if(arr.length==0 || arr.length==1)// Check if the array is empty or has only one element
			return "up";// If so, return "up" as it is considered sorted
		if(index == arr.length-1)// Check if the current index is at the end of the array
			return diriction;// If so, return the current direction
		// Check if the current element is less than the next element and the direction is either empty or "up"
		if(arr[index]<arr[index+1] && (diriction.equals("") || diriction.equals("up"))) 
			return isSortedArray(arr, index+1, "up");// Recursively call with the next index and "up" direction
		// Check if the current element is greater than the next element and the direction is either empty or "down"
		if(arr[index]>arr[index+1] && (diriction.equals("") || diriction.equals("down"))) 
			return isSortedArray(arr, index+1, "down");// Recursively call with the next index and "down" direction
		// If none of the above conditions are met, return "none" as the array is not sorted
		return "none";
	}//
}