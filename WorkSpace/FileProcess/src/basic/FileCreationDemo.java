package basic;

import java.io.File;
import java.io.IOException;

public class FileCreationDemo {
	File file=new File("D:\\dmeo\\Document.properties");
	public static void main(String[] args) {
		try {
			FileCreationDemo demo=new FileCreationDemo();
			demo.createFile();
			demo.fileExists();
			demo.fileProperties();
			demo.renameFile();
			demo.deleteFile();
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

	}
	public void createFile() {
		
		try {
	if (file.createNewFile()) {
		System.out.println("new file is created.");
	}else {
		
		System.out.println("file is already created.");
	}
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
	
	public void fileExists() throws IOException {
		if(file.exists()) {
			System.out.println("file alredy exists");
		}else {
			file.createNewFile();
			System.out.println("new file is created");
		}
	}
	
	public void fileProperties() {
		try {
			String fileName = file.getName();
			System.out.println("file name:-"+fileName);
			long size = file.length();
			System.out.println(size);
			String path = file.getAbsolutePath();
			System.out.println(path);
		} catch (Exception e) {
			// TODO: handle exception
		}
	}
	
	void deleteFile() {
		try {
			if (file.delete()) {
				System.out.println(file.getName()+" is delete");
			}else {
				System.out.println("file is exsits.");
			}
			
		} catch (Exception e) {
			// TODO: handle exception
		}
	}
	void renameFile() {
		try {
			 File renamed = new File("D:\\demo\\Personal.txt");
		        if (file.renameTo(renamed)) {
		            System.out.println("File renamed successfully.");
		            file = renamed;  // update reference after rename ❗
		        } else {
		            System.out.println("Failed to rename file.");
		        }
		} catch (Exception e) {
			// TODO: handle exception
		}
	}

}
