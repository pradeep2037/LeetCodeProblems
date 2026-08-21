package LeetCodeProblems;

public class Practice {

	public static void main(String[] args) {

		String str = "mn:pradeep,sm:anuradha,com:infosys";

		String[] words = str.split(",");
		
		
		String value = "sm";
		String actualValue = "";
		for (String string : words) {
//			System.out.println(string);
			if(string.contains(value)) {
				String[] wd = string.split(":");
				System.out.println(wd[1]);
//				for (String st : wd) {
//					System.out.println(st);
//				}
			}
		}

	}

}
