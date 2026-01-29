package Byte_Streams;

import java.io.BufferedInputStream;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;
import java.util.stream.Collectors;

public class BufferedInputStreamDemo {

	public static void main(String[] args) throws IOException,FileNotFoundException{
		Path p=Paths.get("D:\\WorkSpace\\Docker");
		List<Path> fileList = Files.list(p).filter(Files::isRegularFile)
				.collect(Collectors.toList());
		fileList.forEach(file->{
            System.out.println("Reading file: " + file.getFileName());

			try(BufferedInputStream bis=new BufferedInputStream(new FileInputStream(file.toString()))){
				byte[] buffer = new byte[1024]; // 1 KB buffer
	            int bytesRead;
	            while ((bytesRead = bis.read(buffer)) != -1) {
                    System.out.print(new String(buffer, 0, bytesRead));
	            }
			} catch (FileNotFoundException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			} catch (IOException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		});
	}
}
