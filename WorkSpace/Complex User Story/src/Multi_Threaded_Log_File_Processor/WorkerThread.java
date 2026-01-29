package Multi_Threaded_Log_File_Processor;

import java.nio.ByteBuffer;
import java.time.LocalTime;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class WorkerThread implements Runnable {
	AtomicInteger count=new AtomicInteger();
	final ByteBuffer buffer;
	final CountDownLatch lath;
	public WorkerThread( CountDownLatch lath, ByteBuffer buffer) {
		this.buffer = buffer;
		this.lath = lath;
		
	}

	@Override
	public void run() {
		try {
			Thread.sleep(400);
			LocalTime statrTime = LocalTime.now();
			System.out.println(Thread.currentThread().getName()+"file is process.");
			char c = 0;
			while(buffer.hasRemaining()) {
				 c=(char)buffer.get();
			}
			Pattern errorPattern = Pattern.compile("(ERROR|WARN|EXCEPTION)");
			Matcher matcher = errorPattern.matcher(String.valueOf(c));
			int matches = 0;
			while (matcher.find()) {
			    matches++;   // Count each match
			}
			if(matches>0) {
				count.addAndGet(matches);
			}
			LocalTime endTime = LocalTime.now();
			System.out.println(count.get());
			System.out.println("Total time:-"+endTime);
			lath.countDown();
			} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}

}
