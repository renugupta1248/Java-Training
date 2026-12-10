package Arrays;

public class Program3_EvenOddNumber {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int arr[]= {11, 24, 35, 42, 56, 67, 80, 93};
		int evencount=0;
		int oddCount=0;
		for(int i=0;i<arr.length;i++) {
			if (arr[i]%2==0)
				evencount++;
			else
				oddCount++;
		}
		System.out.println("Even Count: "+evencount);
		System.out.println("Odd Count: "+oddCount);

	}

}
