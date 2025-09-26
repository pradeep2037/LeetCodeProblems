package LeetCodeProblems;

public class TwoSumProblem1 {

	public static void main(String[] args) {
		
		int [] nums = {2 ,7 ,11, 15};
		
		for(int i=0;i<nums.length;i++) {
			for(int j=i+1;j<nums.length;j++) {
				if(nums[i]+nums[j]==9) {
					
					//Printing Indexes of i,j
					System.out.println(i+","+j);
				}
			}
		}
	}
}
