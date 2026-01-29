package Reading_Text_Files;

import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;
import java.util.stream.Collectors;

public class FileReaderDemo {

	public static void main(String[] args) {

		try {
			Path path=Paths.get("D:\\WorkSpace\\Docker");
			getFile(path);
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}

	static void getFile(Path path) throws IOException {
		if (Files.exists(path)) {
			
			List<Path> fileList = Files.list(path)
				    .filter(Files::isRegularFile)
					.collect(Collectors.toList());
			fileList.forEach(file->{
				 int charCount = 0;  // reset for each file

				try(FileReader read=new FileReader(file.toFile())){
					 int ch;
		                while ((ch = read.read()) != -1) {  
		                    charCount++;  // count characters
		                }

		                System.out.println(file.getFileName() + " → " + charCount + " characters");

				} catch (IOException e) {
					
					e.printStackTrace();
				} 
			});
		} else {
			System.out.println("Folder does not exist!");

		}
	}
}
