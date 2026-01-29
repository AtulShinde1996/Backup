package basic;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class CSVFileCreation {

	public static void main(String[] args) throws IOException {
		
		  String timestamp = LocalDateTime.now()
	                .format(DateTimeFormatter.ofPattern("yyyy-MM-dd_HH-mm-ss"));

	        String fileName = timestamp + "_demo.csv";

	        // Correct path
	        Path filePath = Paths.get("D:\\FileHandling\\CSV Files\\" + fileName);

	        try {
	            // 1. Create directory (parent only)
	            Files.createDirectories(filePath.getParent());

	            // 2. Create file (only if not exists)
	            if (Files.notExists(filePath)) {
	                Files.createFile(filePath);
	                System.out.println("File created: " + filePath);
	            } else {
	                System.out.println("File already exists: " + filePath);
	            }

	        } catch (IOException e) {
	            e.printStackTrace();
	        }
	        
	        
	        //create a directories
	        Files.createDirectories(filePath, null);
	        
	        //temprary
	        Files.createTempDirectory(filePath, fileName, null);
	        
	        // file creation
	        Files.createFile(filePath, null);
	        
	        //trmp
	        Files.createTempFile(filePath, timestamp, fileName, null);
	        
	        
	        //delete file
	        Files.delete(filePath);
	        
	        //if exsits
	        Files.deleteIfExists(filePath);
	        
	        // exists file in folder
	        Files.exists(filePath, null);
	        
	        Files.find(filePath, 0, null, null);
	        
	        Files.getAttribute(filePath, fileName, null);
	        
	        // check directory
	        Files.isDirectory(filePath, null);
	        
	        
	      
	        
	        
	        
	        
	        
	        
	        
	        
	        
	        
	        
	        
	        
	        
	        
	        
	        
	        
	        
	        
	        
	        
	        
	}
}
