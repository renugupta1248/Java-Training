package weeklyAssignment;

public class Assignment4_SecondLargestNumber {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int[] num= new int[7];
		num[0]=12;
		num[1]=45;
		num[2]=7;
		num[3]=8;
		num[4]=34;
		num[5]=89;
		num[6]=56;
		int sort=0;
		int max=num[0];
		
		for (int index=0; index<num.length; index++) {
			
			if (num[index]>max);
			max=num[index];
			
		}
		
		System.out.println("Second Largest Number:" +max );
		

	}
	

}
