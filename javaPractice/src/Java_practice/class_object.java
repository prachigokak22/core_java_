////practices 12-3-26
//
//package Java_practice;
//
//public class class_object {
//
//	String name;
//	int age ;
//	
//	 public void printname() {
//		 System.out.println(this.name);
//		 System.out.println(this.age);
//	 }
//	
//	public static void main(String[] args) {
//	
//		class_object co = new class_object();
//		co.name ="Pracji";
//		co.age=24;
//		
//		co.printname();
//		
//	}
//}

//package Java_practice;
//
//public class class_object {
//	public class Student {
//		String name;
//		int age;
//		
//		
//		void dispaly () {
//			System.out.println(name);
//			System.out.println(age);
//		}
//	};
//	public static void main(String[] args) {
//		Student s1 = new Student();
//		s1.name = "Prachi";
//		s1.age = 24;
//		
//		s1.dispaly();
//	}
//	
//}

package Java_practice;

public class class_object {

    static class Student {

        String name;
        int age;

        void display() {
            System.out.println(name);
            System.out.println(age);
        }
    }

    public static void main(String[] args) {

        Student s1 = new Student();

        s1.name = "Prachi";
        s1.age = 24;

        s1.display();
    }
}