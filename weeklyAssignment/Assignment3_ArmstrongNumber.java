package weeklyAssignment;

public class Assignment3_ArmstrongNumber {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int original=153;
		int temp=original;
		int sum=0;
		
		for (;temp>0;) {
			
		int num =temp%10; //3
		int cube=num*num*num; //27
		sum=sum+cube;	//27
		temp=temp/10;
		}
		
		if(original==sum)
		
		System.out.println(original+" is an Armstrong number");
		
		else
			
			System.out.println(original+" is not an Armstrong number");
	}

}
