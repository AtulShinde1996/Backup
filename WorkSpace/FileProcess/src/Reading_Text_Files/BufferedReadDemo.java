package Reading_Text_Files;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;
import java.util.stream.Collectors;

public class BufferedReadDemo {

	
	public static void main(String[] args) throws IOException {
		Path path=Paths.get("D:\\WorkSpace\\Docker");
		if(!Files.exists(path)) {
			 System.out.println("Folder does not exist!");
			 return;
		}
		
		List<Path> fileList = Files.list(path).filter(Files::isRegularFile).collect(Collectors.toList());
		if(fileList.isEmpty()) {
			System.out.println("no one file is present in "+path.getParent());
			return;
		}
		
		for(Path file:fileList) {
			try(BufferedReader rd=new BufferedReader(new FileReader(file.toString()))){
				String line;
				while((line = rd.readLine())!=null) {
					System.out.println(rd.readLine());
				}
				System.out.println("================================================");
			}
		}
	}
}
