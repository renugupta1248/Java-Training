package SampleQuestionsLoop;

public class Program9_SumOFOddNumbers {
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("Using for loop : ");
		int num=1;
		int sum=0;
		
		for (;num<=20;) {
			
			if(num%2 != 0) {
				sum=sum+num;	
			}
			num++;
		}
		
		System.out.println("Sum of Odd numbers between 1 to 20 is: "+sum);
		System.out.println();
		System.out.println();
		System.out.println("Using While loop :");
		
	    int temp=1;
	    int total=0;
	    
	    while(temp<=20) {
	    	
	    	if (temp%2 != 0) {
	    	total=total+temp;
	    	}
	    	temp++;
	    }
	    
	    System.out.println("Total of Odd numbers between 1 to 20 is: "+total);
	    System.out.println();
		System.out.println();
		System.out.println("Using Do While loop :");
		
	    int number=1;
	    int addition=0;
	    
	    do {
	    	
	    	if(number%2 != 0) {
	    		addition=addition+number;
	    	}
	    	number++;
	    }
	    while (number<=20);
	    System.out.println("Addition of Odd numbers between 1 to 20 is: "+addition);
	
	}


}
