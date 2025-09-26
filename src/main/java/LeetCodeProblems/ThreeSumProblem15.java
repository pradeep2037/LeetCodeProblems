package LeetCodeProblems;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;

public class ThreeSumProblem15 {

	public static void main(String[] args) {
		
		int [] a = {-1, 0, 1, 2, -1, -4};
				
		HashSet hs = new HashSet<>();
		
		for(int i=0;i<a.length;i++) {
//			System.out.println(i);
			for(int j=i+1;j<a.length;j++) {
//				System.out.println(j);
				for(int k=j+1;k<a.length;k++) {
//					System.out.println(i+","+j+","+k);
					if(a[i]+a[j]+a[k]==0) {
						List<Integer> triplets = Arrays.asList(a[i],a[j],a[k]);
						Collections.sort(triplets);
						hs.add(triplets);
					}
				}
			}
		}
		
		System.out.println(hs);
	}
}
