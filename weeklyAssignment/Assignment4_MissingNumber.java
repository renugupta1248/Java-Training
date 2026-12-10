package weeklyAssignment;

public class Assignment4_MissingNumber {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int [] arr= {1,2,3,5,6,7,8,9,10};
		
		int sum=0;
		int expSum=0;
		
		for(int i=0;i<arr.length;i++) {
			sum=sum+arr[i];
		}
		System.out.println("Sum of array: "+sum);
		
		for (int j=1;j<=10;j++) {
			expSum=expSum+j;
		}
		System.out.println("Expected sum of the array: "+expSum);
		
		int missingNumber=expSum-sum;
		
		System.out.println("Missing Number: "+missingNumber);


	}

}
