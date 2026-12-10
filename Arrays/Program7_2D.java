package Arrays;

public class Program7_2D {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int marks[][]= {{100,99,98,97},{60,59,58,57}};
		System.out.println(marks[1][0]);
		
		for (int row=0;row<marks.length;row++) {
			for (int col=0; col<marks[row].length;col++)
				System.out.print(marks[row][col]+" ");
			System.out.println();
		}

	}

}
