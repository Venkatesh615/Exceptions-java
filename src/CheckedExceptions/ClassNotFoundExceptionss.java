package CheckedExceptions;

public class ClassNotFoundExceptionss {

	public static void main(String[] args) {
		 try {
			 Class.forName("com.example.Student");
			 System.out.println("Class Loaded Successfully");
		 }
		 catch(ClassNotFoundException e) {
			 System.out.println("exceptions occured == "+e);
		 }
		 finally {
			 System.out.println("continues");
		 }

	}

}
