package CSV_Files;

import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;
import java.util.Scanner;

import com.opencsv.bean.CsvToBean;
import com.opencsv.bean.CsvToBeanBuilder;
import com.opencsv.bean.StatefulBeanToCsv;
import com.opencsv.bean.StatefulBeanToCsvBuilder;
import com.opencsv.exceptions.CsvDataTypeMismatchException;
import com.opencsv.exceptions.CsvRequiredFieldEmptyException;

public class CSVconvertOnject {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter your file path..");
		String userFilePath = sc.next();
		Path path=Paths.get(userFilePath);
		CSVconvertOnject con=new CSVconvertOnject();
		try {
			con.CSVtoObj(path);
			con.objToCSV(path);
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (CsvDataTypeMismatchException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (CsvRequiredFieldEmptyException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		sc.close();
	}

	public void CSVtoObj(Path path) throws IOException {
		if (!Files.exists(path.getFileName())) {
			throw new FileNotFoundException("File is not present...");
		}
		try (FileReader reader = new FileReader(path.toFile())) {

			CsvToBean<Employee> csvToBean = new CsvToBeanBuilder<Employee>(reader)
					.withType(Employee.class)
					 .withThrowExceptions(false)   // skip the line when error is occerss
					 .withOrderedResults(false)    //skip the null value
					.withIgnoreLeadingWhiteSpace(true).build();
			List<Employee> empList = csvToBean.parse();
			empList.forEach(System.out::println);
		}
	}

	public void objToCSV(Path path) throws IOException, CsvDataTypeMismatchException, CsvRequiredFieldEmptyException{
		try(FileWriter wr=new FileWriter(path.toFile())){
			StatefulBeanToCsv<Employee> state=new StatefulBeanToCsvBuilder<Employee>(wr)
					.withThrowExceptions(false)   // skip the line when error is occerss
					 .withOrderedResults(false)    //skip the null value
					.build();
			state.write(new Employee("Atul",28,9657849539l));
			
		}
		System.out.println(path.getFileName()+" is creadted suceefully...");
	}
}
