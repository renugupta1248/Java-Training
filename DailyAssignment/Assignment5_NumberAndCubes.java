package DailyAssignment;

public class Assignment5_NumberAndCubes {
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		//Using For loop
		int num=1;
		
		for (;num<=5;num++) {
			System.out.println(num+" -> "+num*num*num);
		}
		
		//Using While Loop
		
		while (num<=5) {
			System.out.print(num+" -> "+num*num*num);
			num++;
		}		
		
	}	

}
