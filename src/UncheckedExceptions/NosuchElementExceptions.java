package UncheckedExceptions;

import java.util.LinkedList;
import java.util.Queue;
import java.util.Scanner;

public class NosuchElementExceptions {
	public static void main(String[] args) {
		Queue<Integer> queue = new LinkedList<>();
		System.out.println(queue.remove());
		 

	}

}
