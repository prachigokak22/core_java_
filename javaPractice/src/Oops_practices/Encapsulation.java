package Oops_practices;


public class Encapsulation {
	//Q1: Student Marks
//	private int studentId;
//	public int getStudentId() {
//		return studentId;
//	}
//	public void setStudentId(int studentId) {
//		this.studentId = studentId;
//	}
//	public int getStudentMarks() {
//		return StudentMarks;
//	}
//	public void setStudentMarks(int studentMarks) {
//		if (studentMarks > 0) {
//			StudentMarks = studentMarks;			
//		}else {
//			System.out.println("Student is fail");
//		}
//		
//	}
//	private int StudentMarks;
	
	// ✅ Q4: Bank Account
	
	private int balance ;
	
    public int getBalance() {
		return balance;
	}
    
	public  void deposite(double ammount) {
    
    	if(ammount > 0) {
    		balance += ammount;
    	}
    	else {
    		System.out.println("Invalid ammount");
    	}
    }
	
	public void withdrawl(double ammount) {
		if (ammount > 0 && ammount <= balance ) {
			balance -= ammount;
			System.out.println("Withdrawl ammount is :" + ammount+"Available balance is :"+balance);
		}
		else {
			System.err.println("Invalid ammount");
		}
    
	}

}
