package UncheckedExceptions;

public class ClassCastExceptions {
	public static void main(String[] args) {
		Object obj = "hello";
		Integer num = (Object) obj;
		System.out.println(num);
	}
}
