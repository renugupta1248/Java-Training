package day3;

class User {
 
	int userId;
	String name;
	User(int userId, String name){
		this.userId=userId;
		this.name=name;
	}
	User(){
		this.userId=1;
		this.name="NA";
	}
	User (int userId){
		this.userId=1;
		this.name="NA";
	}
	}

public class Program_Constructor {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		User user=new User(101,"Rajat");
		System.out.println(user.userId+":"+user.name);
		
		User user2=new User();
		System.out.println(user2.userId+":"+user2.name);
		User user3=new User(103);
		System.out.println(user3.userId+":"+user3.name);
		
		

	}

}
