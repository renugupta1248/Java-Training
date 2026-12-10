package SampleQuestionsLoop;

public class Program_ReplaceCharacter {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		  String str = "banana";

	        char oldChar = 'a';
	        char newChar = 'o';

	        String result = "";

	        for (int i = 0; i < str.length(); i++) {

	            char ch = str.charAt(i);

	            if (ch == oldChar) {
	                result = result + newChar;
	            }
	            else {
	                result = result + ch;
	            }
	        }

	        System.out.println("Output: " + result);

	}
	

}
