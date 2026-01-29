package RandomAccessFile;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;
import java.util.stream.Collectors;

public class RandomAccessFileDemo {

	public static void main(String[] args) throws IOException {
		Path path=Paths.get("D:\\WorkSpace\\Docker");
		List<Path> collect = Files.list(path).filter(Files::isRegularFile).collect(Collectors.toList());
		 String line;
         long pointer = 0;
		for(Path file:collect) {
			System.out.println("file Name:-"+path.getFileName()+"is proceesing");
			try(RandomAccessFile raf=new RandomAccessFile(file.toFile(), "rw")){
				while((line=raf.readLine())!=null) {
					if (line.contains("Rebuild ---> Compose automatically builds")) {
	                    raf.seek(pointer); // go back to the start of this line
	                    String updatedLine = line.replaceFirst("Rebuild", "REBUILD");
	                    raf.writeBytes(updatedLine + System.lineSeparator());
	                    System.out.println("Line updated successfully!");
	                    break; // stop after updating
	                }
	                pointer = raf.getFilePointer();
				}
				
			} catch (FileNotFoundException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			} catch (IOException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}
	}
}
