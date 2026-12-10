package SampleQuestionsLoop;

public class Program7_SumOfNumbers {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int sum=0;
		System.out.println("Using for Loop : ");
		
		for (int num=1; num<=10; num++) {
			sum=sum+num;
		}
		System.out.print("Sum of numbers = "+sum);
		
		System.out.println();
		System.out.println();
		
		System.out.println("using While Loop");
		
		int total=0;
		int i=1;
		while(i<=10) {
			total=total+i;
			i++;
		}
		System.out.print("Total of numbers = "+total);		
		
		System.out.println();
		System.out.println();
		
		System.out.println("using Do While Loop");
		
		int temp=1;
		int Addition=0;
		
		do {
			Addition=Addition+temp;
			temp++;
		}
		while (temp<=10);
		System.out.print("Addition of numbers = "+Addition);		
		}

	}


