package Multi_Threaded_Log_Analyzer_And_Alert_System;

import java.util.concurrent.BlockingDeque;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class LogConsumer implements Runnable {
	final BlockingDeque<String> que;
	final AtomicInteger count;
	public LogConsumer(BlockingDeque<String> que, AtomicInteger count) {
		super();
		this.que = que;
		this.count = count;
	}

	@Override
	public void run() {
		try {
			System.out.println(Thread.currentThread().getName()+"->");
			 Thread.sleep(200);  
			while(true) {
				String log = que.take();
				Pattern errorPattern = Pattern.compile("(ERROR|WARN|EXCEPTION)");
				Matcher matcher = errorPattern.matcher(log);
				int matches = 0;
				while (matcher.find()) {
				    matches++;   // Count each match
				}
				if(matches>0) {
					count.addAndGet(matches);
					 System.out.println(Thread.currentThread().getName() +
	                         " -> Found " + matches + ", Total = " + count.get());
				}
				if(count.get()>2) {
					System.out.println("====== Alert======");
					System.out.println("Alert triggered by line: " + log);
				}
			}
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		
	}

}
