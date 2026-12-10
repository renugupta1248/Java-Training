package DailyAssignment;

public class Assignment5_NumberAndDouble {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int num=1;
		
		//Using For loop
		for (;num<=5;num++) {
			int Double1=num+num;
			System.out.println(num+" -> "+Double1);
		}
		
		// Using While Loop
		while(num<=5) {
			int Double=num+num;
			System.out.println(num+" -> "+Double);
			num++;
		}		
	}
}
