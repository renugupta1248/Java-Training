package day3;





public class Program_Hashcode {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		String str1="Aa";
		System.out.println(str1.hashCode());
		String str2="Bb";
		System.out.println(str2.hashCode());
		
		Student100 s1=new Student100(1,"Rajat");
		System.out.println(s1.hashcode());

		Student100 s2=new Student100(1,"Rajat");
		System.out.println(s2.hashcode());

	}

}
