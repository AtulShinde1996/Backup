package CSV_Files;

import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

import com.opencsv.CSVParser;
import com.opencsv.CSVParserBuilder;
import com.opencsv.CSVReader;
import com.opencsv.CSVReaderBuilder;
import com.opencsv.exceptions.CsvValidationException;

public class LargeCSVRead {

	public static void main(String[] args) throws FileNotFoundException, IOException, CsvValidationException {
		Path path=Paths.get("D:\\FileHandling\\Story\\employees.csv");
		Map<String, Object> map=new HashMap<>();
	     CSVParser parser = new CSVParserBuilder()
	                .withSeparator(',')
	                .withIgnoreLeadingWhiteSpace(true)
	                .withIgnoreQuotations(false)
	                .build();
		
		 try (CSVReader reader = new CSVReaderBuilder(new FileReader(path.toFile()))
	                .withCSVParser(parser)
	                .build()) {

			String [] row = null ;
			while((row=reader.readNext())!=null) {
				System.out.println(Arrays.toString(row));
			}
		}
	}
}
