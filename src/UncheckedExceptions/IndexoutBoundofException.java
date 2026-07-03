package UncheckedExceptions;

import java.util.ArrayList;

public class IndexoutBoundofException {
	public static void main(String[] args) {
		ArrayList<String> list = new ArrayList<>();

        list.add("Java");
        list.add("Selenium");
        list.add("API");
	try {
		System.out.println(list.get(5));
	}
	catch(IndexOutOfBoundsException e) {
		System.out.println(e);
	}
}
