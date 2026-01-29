package Byte_Streams;

import java.io.FileInputStream;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;
import java.util.stream.Collectors;

public class FileInputStreamDemo {

	public static void main(String[] args) {
		Path path=Paths.get("D:\\WorkSpace\\Docker");
		try {
			getAllFiles(path);
		} catch (Exception e) {
			// TODO: handle exception
		}
	}
	
	public static void getAllFiles(Path path) throws IOException {
		if(!Files.exists(path)) {
			System.out.println(path+"-"+"Folder is not exists.");
			return;
		}
		
		List<Path> collect = Files.list(path).filter(Files::isRegularFile).collect(Collectors.toList());
		for(Path file:collect) {
			try(FileInputStream ip=new FileInputStream(file.toString())){
				byte [] buffer=new byte[1024]; // 1kb per second
				int byteRead;
				while((byteRead=ip.read(buffer))!=1) {
					  System.out.println(new String(buffer, 0, byteRead));  //convert byte to string
				}
			}
		}
	}
}
