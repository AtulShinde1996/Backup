package Writing_Text_Files;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Arrays;
import java.util.List;

public class BufferedWriterDemo {

	public static void main(String[] args) {

		try {
			String formatedDate = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd_HH-mm-ss"));
			String fileName = formatedDate + "_Buffered.txt";
			Path path = Paths.get("D:\\FileHandling\\BufferedWriterDemo", fileName);
			chechDirectories(path);
			List<String> sentences = Arrays.asList("The sun rises in the east.", "She reads a book every evening.",
					"Java is a powerful programming language.", "I like to learn new technologies.",
					"He goes to the gym every morning.", "They are working on a new project.",
					"The file was saved successfully.", "We enjoy watching movies on weekends.",
					"The teacher explained the lesson clearly.", "I wrote a message using BufferedWriter.",
					"The weather is very pleasant today.", "He bought a new laptop yesterday.",
					"The kids are playing in the park.", "My phone battery is running low.",
					"She prepared a delicious meal.", "The program executed without errors.",
					"I need to complete this assignment.", "The dog barked loudly at night.",
					"I am learning file handling in Java.", "The meeting will start at 10 AM.");
			writeAFile(path, sentences);
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

	}

	public static void chechDirectories(Path path) {
		try {
			if (Files.notExists(path.getParent())) {
				Files.createDirectories(path.getParent());
				System.out.println("Folder is created.." + path.getParent());
			}
			System.out.println("Folder is alredy created");
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

	}

	public static void writeAFile(Path path, List<String> list) throws IOException {
		try (BufferedWriter bf = new BufferedWriter(new FileWriter(path.toFile()))) {
			list.forEach(s -> {
				try {
					bf.write(s,0,10);
					bf.newLine();
				} catch (IOException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
			});
			bf.flush(); // optional, auto-flushed on close
			System.out.println("File written successfully with BufferedWriter.");
		}
	}
}
