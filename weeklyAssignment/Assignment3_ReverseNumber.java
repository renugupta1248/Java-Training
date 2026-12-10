package weeklyAssignment;

public class Assignment3_ReverseNumber {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int num=12345;
		int revnum=0;
		System.out.println("Input Number:"+num);
		System.out.print("Reverse Number:");
		
		for(;num>=1;) {
			
			revnum=(num%10);
			System.out.print(revnum);
			num=num/10;
		}
		

	}

}
