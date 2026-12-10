package weeklyAssignment;

public class Assignment3_PalindromeNumber {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int num=1221;
		int original=num;
		int reverse=0;
		
		for(;num>0;) {
			
			int lastdigit=num%10; //1 2 2 1
			reverse=reverse*10+lastdigit; //122
			num=num/10;
		}
		
		if(original==reverse)
			System.out.println(original+" is a palindrome");
		else
			System.out.println(original+" is not a palindrome");
				

	}

}
