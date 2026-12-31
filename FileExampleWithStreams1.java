package amrithatest;


	import java.io.File;
	import java.io.IOException;
	import java.util.stream.Stream;

	public class FileExampleWithStreams1 {

	    public static void main(String[] args) {
	        // List of file paths
	        String[] filePaths = { "c:/anil/myfile1.txt", "c:/anil/myfile2.txt", "c:/anil/myfile3.txt" };

	        // Using streams to process the file paths
	        Stream.of(filePaths)
	            .map(File::new)  // Convert each file path into a File object
	            .forEach(file -> {
	      
	                    try {
							if (file.createNewFile()) {
							    System.out.println("File created: " + file.getName());
							} else {
							    System.out.println("File already exists: " + file.getName());
							}
						} catch (IOException e) {
							// TODO Auto-generated catch block
							e.printStackTrace();
						}
	            
	               
	            });
	    }
	}



