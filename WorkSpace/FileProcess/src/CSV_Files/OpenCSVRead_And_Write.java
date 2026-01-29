package CSV_Files;

import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

import com.opencsv.CSVParser;
import com.opencsv.CSVParserBuilder;
import com.opencsv.CSVReader;
import com.opencsv.CSVReaderBuilder;
import com.opencsv.CSVWriter;
import com.opencsv.exceptions.CsvValidationException;


public class OpenCSVRead_And_Write{

	public static void main(String[] args) throws CsvValidationException, IOException {

		Path readPath =Paths.get("D:\\FileHandling\\CSV Files");
		Path writePath=Paths.get("D:\\FileHandling\\CSV Files\\WriteCSV");
		OpenCSVRead_And_Write demo=new OpenCSVRead_And_Write();
		demo.readCSV(readPath);
		demo.writeCSV(writePath);
	}
	
//	public void readCSV(Path path) throws IOException, CsvValidationException {
//		if(!Files.exists(path)) {
//			throw new FileNotFoundException();
//		}
//		List<Path> files = Files.list(path)
//				.filter(Files::isRegularFile)
//				.filter(f -> f.toString().endsWith(".csv"))
//				.collect(Collectors.toList());
//		files.forEach(file->{
//			System.out.println("File Name:-"+file.getFileName()+"is processed..");
//			try(CSVReader reader=new CSVReader(new FileReader(file.toFile()))){
//				String [] lines;
//				while((lines=reader.readNext())!=null) {
////					for(String line:lines) {
////						  System.out.print(line.trim() + "   ");
////					}
//			        String[] cleaned = Arrays.stream(lines)
//			                .map(String::trim)      // remove spaces
//			                .filter(s -> !s.isBlank()) // remove empty columns
//			                .toArray(String[]::new);
//
//			        System.out.println(Arrays.toString(cleaned));
//				}
//			} catch (FileNotFoundException e) {
//				// TODO Auto-generated catch block
//				e.printStackTrace();
//			} catch (IOException e) {
//				// TODO Auto-generated catch block
//				e.printStackTrace();
//			} catch (CsvValidationException e) {
//				// TODO Auto-generated catch block
//				e.printStackTrace();
//			}
//		});
//		
//		System.out.println("Open csv read sucessfully...");
//	}
	public void readCSV(Path path) throws IOException, CsvValidationException {
	    if (!Files.exists(path)) {
	        throw new FileNotFoundException("Directory not found: " + path);
	    }

	    List<Path> files = Files.list(path)
	            .filter(Files::isRegularFile)
	            .filter(f -> f.toString().endsWith(".csv"))
	            .collect(Collectors.toList());

	    for (Path file : files) {

	        System.out.println("File Name: " + file.getFileName() + " is processed...");

	        // --- Custom Parser for | separated CSV ---
	        CSVParser parser = new CSVParserBuilder()
	                .withSeparator('|')
	                .withIgnoreLeadingWhiteSpace(true)
	                .withIgnoreQuotations(false)
	                .build();

	        try (CSVReader reader = new CSVReaderBuilder(new FileReader(file.toFile()))
	                .withCSVParser(parser)
	                .build()) {

	            String[] line;

	            while ((line = reader.readNext()) != null) {

	                // CLEAN: trim + remove blanks
	                String[] cleaned = Arrays.stream(line)
	                        .map(String::trim)
	                        .filter(s -> s != null && !s.trim().isEmpty()) 
	                        .toArray(String[]::new);

	                System.out.println(Arrays.toString(cleaned));
	            }

	        } catch (Exception e) {
	            e.printStackTrace();
	        }
	    }

	    System.out.println("OpenCSV read successfully...");
	}
	
	public void writeCSV(Path path) throws IOException {

	    String fileName = "demo.csv";
	    Path filePath = path.resolve(fileName);
	    if (!Files.exists(path)) {
	        throw new FileNotFoundException("Directory does not exist: " + path);
	    }
	    try (CSVWriter writer = new CSVWriter(new FileWriter(filePath.toFile()))) {

	        writer.writeNext(new String[] {"name", "Designation", "Salary"});
	        writer.writeNext(new String[] {"Atul", "Java Developer", "200000"});
	    }

	    System.out.println("Write OpenCSV successfully...");
	}

}
