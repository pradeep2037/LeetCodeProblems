package LeetCodeProblems;

import java.util.ArrayList;

public class DNASequenceProblem187 {

	public static void main(String[] args) {
		
		String s = "AAAAACCCCCAAAAACCCCCCAAAAAGGGTTT";
		
		ArrayList arr = new ArrayList<>();
		
		ArrayList seenList = new ArrayList<>();
		ArrayList repeatedList = new ArrayList<>();
		
		
		//Taking 10 SubStrings from the input and storing in array
		for(int i=0;i<=s.length()-10;i++) {
			arr.add(s.substring(i,i+10));
		}
		
		
		//Filtering Array
		for(int i=0;i<arr.size();i++) {
			if(!seenList.contains(arr.get(i))) {
				seenList.add(arr.get(i));
			}
			else {
				repeatedList.add(arr.get(i));
			}
		}
		
		System.out.println(repeatedList);		
	}
}
