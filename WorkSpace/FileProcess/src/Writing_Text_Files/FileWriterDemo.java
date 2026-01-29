package Writing_Text_Files;

import java.io.FileWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Arrays;
import java.util.List;

public class FileWriterDemo {

	public static void main(String[] args) {
		
		String fileName="output.txt";
		Path path=Paths.get("D:\\FileHandling\\CSV Files\\",fileName);
		
		try {
			if(Files.notExists(path.getParent())) {
					Files.createDirectories(path.getParent());
			}
			List<String>words=Arrays.asList("Max","Thomus","Glinda","Alex");
			try(FileWriter fw=new FileWriter(path.toFile(),true)){
				fw.write("Hello FileWriter!\n");
	            fw.write("This overwrites the file if it exists.");
	            fw.write("9527206577");
	            System.out.println("File written successfully.");
	           words.forEach(s->{
	        	   try {
					fw.write(s+"\n");
				   } catch (IOException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				   }
	           });
				
			}
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
}
