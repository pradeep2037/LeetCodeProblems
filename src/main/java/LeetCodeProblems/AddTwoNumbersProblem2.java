package LeetCodeProblems;

import java.util.ArrayList;

public class AddTwoNumbersProblem2 {

	public static void main(String[] args) {
		
		int[] l1 = { 2, 4, 3};
		int [] l2 = {5, 6, 4};
		
		int i=0;
		int j=0;
		int carry = 0;
		
		ArrayList arr = new ArrayList<>();
		
		while(i< l1.length || j< l2.length || carry!=0 ) {
			int x = (i<l1.length)?l1[i]:0;
			int y = (j<l2.length)?l2[j]:0;
			
			int sum = x+y+carry;
			
			//To Store Remainder Value         In 18 storing 8
			int store = sum%10;
			arr.add(store);
			
			//To Store Quotient Value          In 18 storing 1 means giving to another number by carrying
			carry = sum/10;
			i++;
			j++;
		}
		
		System.out.println(arr);
	}
}
