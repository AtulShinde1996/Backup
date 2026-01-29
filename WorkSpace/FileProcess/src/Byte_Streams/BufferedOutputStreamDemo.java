package Byte_Streams;

import java.io.BufferedOutputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Scanner;

public class BufferedOutputStreamDemo {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		while(true) {
			System.out.println("Enter your Full Name.");
			String fullname = sc.nextLine();
			System.out.println("Enter your MobileNumber");
			long mobileNumber = sc.nextLong();
			System.out.println("Enter your Address");
			String address = sc.nextLine();
			System.out.println("Enter your compny name.");
			String company = sc.nextLine();
			String userDatils = null;
			if(sc.nextLine().equalsIgnoreCase("stop"))break;
			try {
				userDatils = userDatils(fullname,mobileNumber,address,company);
			} catch (FileNotFoundException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			} catch (IOException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			System.out.println(userDatils);
		}
	}
	static String userDatils(String fullname, long mobileNumber, String address, String company) throws FileNotFoundException, IOException {
		try(BufferedOutputStream bfo=new BufferedOutputStream(new FileOutputStream("D:\\WorkSpace\\otputStream\\user.txt",true))){
			bfo.write(fullname.getBytes());
			System.lineSeparator();
			bfo.write(String.valueOf(mobileNumber).getBytes());
			bfo.write(address.getBytes());
			System.lineSeparator();
			bfo.write(company.getBytes());
			System.lineSeparator();
			System.out.println("==========================");
		}
		return "user added suceefully...";
	}
}
