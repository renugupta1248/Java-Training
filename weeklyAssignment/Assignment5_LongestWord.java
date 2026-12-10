package weeklyAssignment;

public class Assignment5_LongestWord {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		String str = "Java programming is interesting";

        String[] words = str.split(" ");

        String longest = "";

        for (int i = 0; i < words.length; i++) {

            if (words[i].length() > longest.length()) {
                longest = words[i];
            }
        }

        System.out.println("Longest word: " + longest);

	}
	

}
