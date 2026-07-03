package CheckedExceptions;

import java.io.FileInputStream;
import java.io.FileNotFoundException;

public class FilenotfoundException {

	public static void main(String[] args) {
		try {
			FileInputStream file = new FileInputStream("C:\\\\Users\\\\Admin\\\\Documents\\\\sample.txt");
			System.out.println("file successfully uploaded");
		}
		catch(FileNotFoundException e){
			System.out.println("exception occured == "+e);
		}
		finally {
			System.out.println("continues program");
		}
	}

}
