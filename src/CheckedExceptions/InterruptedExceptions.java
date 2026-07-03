package CheckedExceptions;

public class InterruptedExceptions {

	public static void main(String[] args) {
		
		 try {
	            System.out.println("Thread is sleeping...");

	            Thread.join(5000); // Sleep for 5 seconds

	            System.out.println("Thread woke up.");
	        }
	        catch (InterruptedException e) {
	            System.out.println("Thread was interrupted!");
	        }

	}

}
