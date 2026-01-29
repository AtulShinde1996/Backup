package Serialization_And_Deserialization;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;
import java.util.stream.Collectors;

public class DeserializationDemo {
	
	public static void main(String[] args) throws IOException {
		Path path=Paths.get("D:\\WorkSpace\\otputStream\\ObjectOutputStream");
		if(!Files.exists(path)) {
			System.err.println("Direcytors not found..");
			return;
		}
		List<Path> collect = Files.list(path).filter(Files::isRegularFile).collect(Collectors.toList());
		collect.forEach(file->{
			try(ObjectInputStream oos=new ObjectInputStream(new FileInputStream(file.toFile()))){
				List<Student>details=(List<Student>) oos.readObject();
				System.out.println(details);
			} catch (FileNotFoundException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			} catch (IOException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			} catch (ClassNotFoundException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		});
		
	}

}
