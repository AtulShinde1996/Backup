package Multi_Threaded_Log_Analyzer_And_Alert_System;

import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.concurrent.BlockingDeque;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.atomic.AtomicInteger;

public class Main {

	public static void main(String[] args) {
		BlockingDeque<String>queue=new LinkedBlockingDeque<>(100);
		Path logPath=Paths.get("D:\\Document\\sample_app.log");
		AtomicInteger intger=new AtomicInteger(0);
		Thread t1=new Thread(new LogProducer(queue, logPath));
		t1.setName("Logproducer");
		t1.start();
		
		ExecutorService service=Executors.newFixedThreadPool(4);
		for (int i = 0; i < 4; i++) {
            service.submit(new LogConsumer(queue,intger));   // <- Correct!
        }
		service.shutdown();
	}
}
