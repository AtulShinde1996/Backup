package CSV_Files;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

public class Basic_Read_And_Write_CSV {

	public static void main(String[] args) throws IOException {
		
		Path readPath=Paths.get("");
		Path writePath=Paths.get("");
		Basic_Read_And_Write_CSV csvdemo=new Basic_Read_And_Write_CSV();
		csvdemo.readCSVFile(readPath);
		csvdemo.writeCSVFile(writePath);
	}
	
	public void readCSVFile(Path path) throws IOException {
		Boolean directoryChacking = directoryChacking(path);
		if(directoryChacking) {
		try(BufferedReader reader=new BufferedReader(new FileReader(path.toFile()))){
			String line;
			while((line=reader.readLine())!=null) {
				String[] data = line.split(",");
				System.out.println("Name: " + data[0] + ", Age: " + data[1]);			}
		}
		System.out.println(path.getFileName()+" is read data complitaly...");
		}else {
			System.err.println("Folder is not Found...");
			return;
		}
	}
	
	public void writeCSVFile(Path path) throws IOException {
		Boolean directoryChacking = directoryChacking(path);
		if(directoryChacking) {
			try(BufferedWriter write=new BufferedWriter(new FileWriter(path.toFile()))){
				write.write("Name,Age");
				write.newLine();
				write .write("MAX,30");
				write.newLine();
			}
		}else {
			System.err.println(new RuntimeException("Some technical issue.."));
		}
	}
	
	public Boolean directoryChacking(Path path) throws FileNotFoundException
	{
		if(!Files.exists(path.toAbsolutePath())) {
			throw new FileNotFoundException("File is not Present..");
		}
		return true;
	}
}
