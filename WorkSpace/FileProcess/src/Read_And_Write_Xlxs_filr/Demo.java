package Read_And_Write_Xlxs_filr;

import java.io.FileInputStream;
import java.io.IOException;
import java.nio.file.*;
import java.util.List;
import java.util.stream.Collectors;

import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.apache.poi.xssf.usermodel.XSSFSheet;

public class Demo {

    public static void main(String[] args) throws IOException {
        Path path = Paths.get("D:\\WorkSpace\\otputStream\\Copy of PPC_ALL.xlsx");

        List<Path> files = Files.list(path)
                .filter(s -> s.toString().toLowerCase().endsWith(".xlsx"))
                .collect(Collectors.toList());

        for (Path file : files) {
            try (FileInputStream fis = new FileInputStream(file.toFile());
                 XSSFWorkbook workbook = new XSSFWorkbook(fis)) {

                // Read first sheet
                XSSFSheet sheet = workbook.getSheetAt(0);

                // Example: print first 5 rows
                for (int r = 0; r < Math.min(5, sheet.getPhysicalNumberOfRows()); r++) {
                    for (Cell cell : sheet.getRow(r)) {
                        System.out.print(cell.toString() + "\t");
                    }
                    System.out.println();
                }

            } catch (IOException e) {
                System.out.println("Error reading file: " + file.getFileName());
                e.printStackTrace();
            }
        }
    }
}
