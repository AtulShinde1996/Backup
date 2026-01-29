package Serialization_And_Deserialization;

import java.io.*;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectOutputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Arrays;
import java.util.List;

public class SerializationDemoWithAppendData {
	public static void main(String[] args) throws IOException {
		Path path = Paths.get("D:\\WorkSpace\\otputStream\\ObjectOutputStream\\student.ser");

		if (!Files.exists(path.getParent())) {
			Files.createDirectories(path.getParent());
		}
		SerializationDemoWithAppendData d = new SerializationDemoWithAppendData();
		List<Student> details = d.details();
		if (!Files.exists(path.getFileName())) {
			try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(path.toFile()))) {
				oos.writeObject(details);
				System.out.println("Serialization is successfull....");
			}
		} else {
			try (AppendableObjectOutputStream aoos = new AppendableObjectOutputStream(
					new FileOutputStream(path.toFile(), true))) {
				aoos.writeObject(details);
				System.out.println("Appended object successfully!");
			}
		}
	}

	public List<Student> details() {
		return Arrays.asList(new Student("Parmesh varma", 100, "9th", "Ludhiyana school"),
				new Student("Sidhu musevala", 500, "5th", "Chandigad MM school"),
				new Student("Karan ojala", 120, "10th", "wawy school canda"),
				new Student("Max", 555, "5th", "sent zevior school"), new Student("Thomus", 1001, "3th", "ppk school"));
	}
}
