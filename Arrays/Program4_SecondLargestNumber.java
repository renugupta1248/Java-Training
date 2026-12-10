package Arrays;

public class Program4_SecondLargestNumber {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int [] arr= {99,12,45,7,89,56,99};
		int largest=Integer.MIN_VALUE;
		int secondLargest=Integer.MIN_VALUE;
		for (int i=0; i<arr.length-1;i++) {
			if (arr[i]>largest)
			{secondLargest=largest; //7
			largest=arr[i]; //99
			}
			else if (arr[i]>secondLargest &&arr[i]!=largest) {
				secondLargest=arr[i];
			}
		}
		
			
		System.out.println("Largest: "+largest);
		System.out.println("Second Largest: "+secondLargest);

	}

}
