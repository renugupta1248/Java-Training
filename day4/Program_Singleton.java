package day4;

class TestC{
	static private String schoolName;
	private TestC() {
		
	}
	public static String getSchoolName() {
		return schoolName;	
	}
	public static void setSchoolName(String name) {
		if (schoolName==null) {
			schoolName=new String(name);
		}
		else 
			schoolName=name;
	}
	
}

public class Program_Singleton {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
	TestC.setSchoolName("ABC school");;
	String schoolA=TestC.getSchoolName();
	String schoolB=TestC.getSchoolName();
	System.out.println(schoolA);
	TestC.setSchoolName("MNO school");
	System.out.println(TestC.getSchoolName());
	}

}
