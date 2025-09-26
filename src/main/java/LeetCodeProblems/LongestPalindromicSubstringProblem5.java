package LeetCodeProblems;

import java.util.ArrayList;
import java.util.Scanner;

public class LongestPalindromicSubstringProblem5 {

	public static void main(String[] args) {
		
		System.out.println("enter any text : ");
		Scanner input = new Scanner(System.in);
		String value = input.nextLine();
		
		
		// storing possible substrings in array
		ArrayList<String> arr = new ArrayList<String>();
		
		// storing palindromes in palin array
		ArrayList<String> palin = new ArrayList<String>();
		
		// printing possible substrings
		for(int i=0;i<value.length();i++) {
			for(int j=i+1;j<value.length();j++) {
				arr.add(value.substring(i,j));
			}
		}
		
		System.out.println(arr);
		System.out.println("============================================");
				
		
		// checking palindrome or not
		for(int i=0;i<arr.size();i++) {
			String s = new StringBuilder(arr.get(i)).reverse().toString();
			if(arr.get(i).equalsIgnoreCase(s)) {
				palin.add(arr.get(i));
			}
		}
		
		String maxPalin = "";
		
		// checking longest palindrome
		for(int i=0;i<palin.size();i++) {
			if(palin.get(i).length()>maxPalin.length()) {
				maxPalin = palin.get(i);
			}
		}

		System.out.println(maxPalin);
	}
}
