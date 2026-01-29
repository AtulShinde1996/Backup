package Multi_Threaded_Log_Analyzer_And_Alert_System;

import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.nio.file.Path;
import java.util.concurrent.BlockingDeque;
import java.util.concurrent.LinkedBlockingDeque;

public class LogProducer implements Runnable {

	 
	final BlockingDeque<String> qeque;
	 final Path path;
	
	public LogProducer( BlockingDeque<String> qeque,Path path) {
		super();
		this.qeque = qeque;
		this.path=path;
	}

	@Override
	public void run() {
		System.out.println(Thread.currentThread().getName()+"is processing"+"-->"+path.getFileName());
		 try {
			Thread.sleep(200);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}  
		try(BufferedReader reader=new BufferedReader(new FileReader(path.toFile()))){
			String line;
			while((line = reader.readLine())!=null) {
					qeque.put(line);
				
			}
			
		} catch (FileNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
	}

}
