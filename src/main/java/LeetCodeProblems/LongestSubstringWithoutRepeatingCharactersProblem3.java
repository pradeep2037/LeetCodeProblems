package LeetCodeProblems;

import java.util.ArrayList;
import java.util.Scanner;

public class LongestSubstringWithoutRepeatingCharactersProblem3 {

	public static void main(String[] args) {
		
		System.out.println("enter any text : ");
		Scanner input = new Scanner(System.in);
		String value = input.nextLine();
		
		// storing possible substrings in array
		ArrayList<String> arr = new ArrayList<String>();
		
		String longSubString = "";
		
		
		// printing possible substrings
		for(int i=0;i<value.length();i++) {
			for(int j=i+1;j<=value.length();j++) {
				arr.add(value.substring(i,j));
			}
		}
		
//		[abc, aba, abc, b, bc, c]

		// Iterating all substrings whether it has duplicate characters or not
		for(int i=0;i<arr.size();i++) {
			boolean status = true;
			for(int j=0;j<arr.get(i).length();j++) {
				for(int k=j+1;k<arr.get(i).length();k++) {
					if(arr.get(i).charAt(j)==arr.get(i).charAt(k)) {
						status = false;
						break;
					}
				}
				if(status == false) {
					break;
				}
			}
			
			// storing the substring which has unique characters in longSubStr variable
			if(arr.get(i).length()>longSubString.length() && status == true) {
				longSubString = arr.get(i);
			}
		}
		
		System.out.println("=======================");
		System.out.println(longSubString);
		System.out.println(longSubString.length());
	}
}
