package Stringss;

public class Vowels {
	public static void main(String[] args) { 
		
		String str = "KajuKatli";
		int count = 0;
		for (char c : str.toCharArray()) {
			if("aeiouAEIOU".indexOf(c)!=1) {
				count++;
				
			}
		}
		System.out.println(count);
	}

}
