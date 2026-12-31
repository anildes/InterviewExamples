package amrithatest;

import java.io.File;
import java.io.IOException;

public class FileCreationExample {
	
	public static void main(String[] args) {
		
		 File Obj = new File("c:/anil/myfile.txt");
         try {
			if (Obj.createNewFile()) {
			     System.out.println("File created: "
			                        + Obj.getName());
			 }
			 else {
			     System.out.println("File already exists.");
			 }
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
	}
		
	

}
