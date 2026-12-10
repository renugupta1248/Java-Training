package SampleQuestionsLoop;

public class Program10_Factorial {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int num=6;
		int fact=1;
		
		for (;num>=1;) {
			
			fact=(fact*num); //20
			num--;
			
		}
		System.out.println(fact);
		

	}

}
