package DailyAssignment;

public class Assignment6_SkipEvenNumbers {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int num=1;
			
			do {
				
				if (num>15) {
					break;
				}
				if (num % 2==0) {
					num++;
					continue;
				}	
				System.out.print(num+ " ");
				num++;
			}
			while (num<=20);
		}	
	}


