package randompasswordgenerator;

import java.util.Scanner;
import java.util.Random;

public class Main {
	
	public static void main(String[] args) {
		Random random = new Random();//random number generator
		Scanner input = new Scanner(System.in);
		String[] characters = { "!", "\"", "#", "$", "%", "&", "\\", "'", "(", ")", "*", "+", ",", "-", ".", "/", "0", "1", "2", "3", "4", "5", "6", "7", "8", "9", ":", ";", "<", "=", ">", "?", "@", "A", "B", "C", "D", "E", "F", "G", "H", "I", "J", "K", "L", "M", "N", "O", "P", "Q", "R", "S", "T", "V", "W", "X", "Y", "Z", "[", "]", "^", "_", "a", "b", "c", "d", "e", "f", "g", "h", "i", "j", "k", "l", "m", "n", "o", "p", "q", "r", "s", "t", "u", "v", "w", "x", "y", "z", "{", "|", "}", "~" };//all ascii characters with assigned indexes
		boolean loop = true;
		int length, index;
		while (loop == true) {
			String password = "";
			System.out.println("Password length: ");
			length = input.nextInt();//saves input
			for (int i = 0; i < length; i++)//repeats as many times as inputed password length
            {
                index = random.nextInt(0, 91);//random index in characters
                password = password + characters[index];//adds value from characters to password
            }
			System.out.println(password);//outputs results			
		}
	}

}
