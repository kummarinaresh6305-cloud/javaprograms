package myproject;
class Employee{
	int empId;
	String empName;
	int empSal;
	/*Employee(int empId ,String empName , int empSal)
	{
		this.empId = empId;
		this.empName = empName;
		this.empSal = empSal;
	}*/
	void setEmpDetails(int empId ,String empName , int empSal)
	{
		this.empId = empId;
		this.empName = empName;
		this.empSal = empSal;
	}
	void displayempdetails()
	{
		System.out.print(empId+"          ");
		System.out.print(empName+"    ");
		System.out.print(empSal+" ");
		System.out.println("");
	}
}

public class employlist {

	public static void main(String[] args) {
		System.out.print("emp_id  : ");
		System.out.print("emp_name: ");
		System.out.print("emp_sal : ");
		System.out.println("");
		Employee e1 = new Employee();
		e1.setEmpDetails(1,"ram   ",1000);
		e1.displayempdetails();
		Employee e2 = new Employee();
		e2.setEmpDetails(2,"naresh",1000);
		e2.displayempdetails();
		Employee e3 = new Employee();
		
	}

}
