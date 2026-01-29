package Multi_Threaded_Log_File_Processor;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.nio.channels.FileChannel;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class FileProcess {

	public static void main(String[] args) throws IOException, InterruptedException {
		Path path=Paths.get("D:\\workspace\\doc.txt");
		if(!Files.exists(path.getParent())) {
			System.out.println(path.getParent()+"directory not found.");
			return;
		}
		if(!Files.exists(path.getFileName())) {
			throw new FileNotFoundException();
		}
		ExecutorService service=Executors.newFixedThreadPool(4);
		try(FileInputStream fis=new FileInputStream(path.toFile())){
			FileChannel channel = fis.getChannel();
			ByteBuffer buffer=ByteBuffer.allocate(1024);
			
			 int bytesRead;
	            int taskCount = 0;

	            // First: count how many chunks we will read eavery time chunks is reused.
	            while ((bytesRead = channel.read(buffer)) != -1) {
	                taskCount++;
	                buffer.clear();
	            }

			CountDownLatch latch=new CountDownLatch(taskCount);

            // Reset channel position to start
            channel.position(0);
            
			while ((bytesRead=channel.read(buffer)) != -1) {
				buffer.flip();
				
				 // Copy buffer for thread
                ByteBuffer copy = ByteBuffer.allocate(buffer.remaining());
                copy.put(buffer);
                copy.flip();

				
				service.submit(()->{
					new WorkerThread(latch,buffer);
				});
			}
			latch.await();
			service.shutdown();
			
		}
	}
}
