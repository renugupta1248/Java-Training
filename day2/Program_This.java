package day2;

class ParentK{
	String country;
}

class EmployeeK extends ParentK{
	int empId;
	String empName;
	String companyName;
	void setEmpId(int empId) {
		this.empId=empId;
	}
	EmployeeK(int empId, String empName, String companyName){
		this.empId=empId;
		this.empName=empName;
		this.companyName=companyName;
	}
	void print() {
		System.out.println(this.empId+":"+this.empName+":"+this.companyName+":"+this.country);
	}
}

public class Program_This {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
       // System.out.println("Hello");
		
	}

}
