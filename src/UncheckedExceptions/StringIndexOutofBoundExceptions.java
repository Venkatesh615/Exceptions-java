package UncheckedExceptions;

public class StringIndexOutofBoundExceptions {
	public static void main(String[] args) {
		String name = "venkatesh";
		
		try {
			System.out.println(name.charAt(10));
		}
		catch(StringIndexOutOfBoundsException e) {
			System.out.println(e);
		}
	}
}
	
