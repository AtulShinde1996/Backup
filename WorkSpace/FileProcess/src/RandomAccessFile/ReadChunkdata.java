package RandomAccessFile;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;
import java.util.stream.Collectors;

public class ReadChunkdata {

	public static void main(String[] args) throws FileNotFoundException, IOException {
		Path path=Paths.get("D:\\WorkSpace\\Docker");
		List<Path> collect = Files.list(path).filter(Files::isRegularFile).collect(Collectors.toList());

		for(Path file:collect) {
			System.out.println("File Name:--> "+file.getFileName());
			try (RandomAccessFile raf = new RandomAccessFile(file.toFile(), "r")) {
			    int chunkSize = 1024;  // 1 KB
			    byte[] buffer = new byte[chunkSize];
			    int bytesRead;

			    while ((bytesRead = raf.read(buffer)) != -1) {
			        // process the chunk
			        String text = new String(buffer, 0, bytesRead);
			        System.out.println(text);
			        System.out.println("********************************");
			    }
			    
		}
		}
		
		
}
}
