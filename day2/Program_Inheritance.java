package day2;

public class Program_Inheritance {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		BookRating bookRating=new BookRating();
		bookRating.userId=1;
		bookRating.feedback="Such a lovely book.";
		bookRating.doYouLike=true;
		
		System.out.println(bookRating.userId+" : "+bookRating.feedback+" : "+bookRating.doYouLike);
		
		

	}

}
