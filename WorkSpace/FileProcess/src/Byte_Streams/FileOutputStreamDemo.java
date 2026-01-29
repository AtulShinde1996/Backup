package Byte_Streams;

import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Scanner;

public class FileOutputStreamDemo {

	public static void main(String[] args) throws FileNotFoundException, IOException {
		Scanner sc=new Scanner(System.in);
		
		Path path=Paths.get("D:\\WorkSpace\\otputStream\\user.txt");
		if(!Files.exists(path.getParent())) {
			Files.createDirectories(path.getParent());
		}
		try(FileOutputStream out=new FileOutputStream(path.toString(),true)){
		while(true) {
			System.out.println("Enter your sentence !.");
			String nextLine = sc.nextLine();
			if (nextLine.equalsIgnoreCase("exit")) {
				System.out.println("Exiting... Bye!");
				break;
			}
			out.write((nextLine + System.lineSeparator()).getBytes());
		
			System.out.println("user input write suceesfully..");
		}
		}
	}
}
