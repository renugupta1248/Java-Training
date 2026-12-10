package weeklyAssignment;

public class Assignment3_SumOfEvenNumbers {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int sum=0;
		
		for (int i=1; i<=50;i++) {
			
			if (i % 2==0) {
			sum=sum+i;
			i++;
			}
		else 
		
			continue;
		
	}
		
		System.out.println("Sum of even numbers : "+sum);

	}

}
