package day3;

abstract class Rating {
	int ratingPts;
	
	abstract void defaultRatingPts();
}
class GroceryRating extends Rating
{
	void defaultRatingPts() {
		this.ratingPts=1;
	}
}
class DroneRating extends Rating{
	void defaultRatingPts() {
		this.ratingPts=4;
	}
}
    public class Program_AbstractClass{
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		//Rating obj=new Rating();

	}

}
