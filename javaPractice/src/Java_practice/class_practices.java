package Java_practice;

public class class_practices {
	
  String name;
  int age ;
  double marks;
  
  public class_practices() {
	// TODO Auto-generated constructor stub
	name = "Prachi";
	age = 23;
	marks =250.26;
}
  
  public void dispaly() {
   System.out.println(this.name);	
   System.out.println(age);
   System.out.println(marks);
}
  
  public static void main(String[] args) {
	
	  class_practices c1 = new class_practices();
	  c1.dispaly();
}
  

}
