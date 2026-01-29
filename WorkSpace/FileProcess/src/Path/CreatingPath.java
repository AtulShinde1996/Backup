package Path;

import java.nio.file.FileSystem;
import java.nio.file.FileSystems;
import java.nio.file.Path;
import java.nio.file.Paths;

public class CreatingPath {

	
	//You can easily create a Path object by using one of the following get methods from the Paths (note the plural) helper class:
	
	
	 static Path p6=Paths.get("C:\\Users\\atul.shinde\\.docker\\bin\\doc.txt");
	
	public static void main(String[] args) {
		
		System.out.println("== 	Creating a Path=====");
		Path path=Paths.get("/tmp/foo");
		System.out.println(path);
		
		Path p1=Paths.get("D:\\File handling");
		System.out.println(p1);
		
//		path p2=filesystems.getdefault().getpath(null, args);
		
		Path p5 = Paths.get(System.getProperty("user.home"),"logs", "foo.log");
		System.out.println(p5);
		System.out.println("==========================================");
		
		System.out.println("==/etrieving Information about a Path==");
		
		
		System.out.println(p6.toString());
		System.out.println(p6.getFileName());
		System.out.println(p6.getNameCount());
		System.out.println(p6.subpath(0, 2));
		System.out.println(p6.getParent());
		System.out.println(p6.getRoot());
		
		
		System.out.println("=====================================");
		System.out.println("==Converting a Path==");
		System.out.printf("%s%n",p6.toUri());
		System.out.println(p6.toAbsolutePath());
		
	}
}
