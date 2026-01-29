package Channel_And_Buffers;

import java.io.BufferedInputStream;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.ByteBuffer;
import java.nio.channels.FileChannel;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;
import java.util.stream.Collectors;

public class Channel_And_Buffers_Demo {
	/*
	 * ❌ BUG in your code
	 * 
	 * You wrote:
	 * 
	 * int byteread = channel.read(buffer);
	 * 
	 * while(channel.read(buffer) != -1) { buffer.flip(); ... }
	 * 
	 * ❗ Problem:
	 * 
	 * You call channel.read(buffer) twice:
	 * 
	 * First time → data goes into buffer (but you never read it)
	 * 
	 * Second time → it overwrites buffer again
	 * 
	 * 👉 So the first batch of bytes is lost.
	 * 
	 * ❌ Second Bug
	 * 
	 * You called channel.read(buffer) inside the while condition.
	 * 
	 * This is dangerous because:
	 * 
	 * You fill the buffer
	 * 
	 * Then immediately flip
	 * 
	 * But next loop you again write into the buffer without clearing first → This
	 * can cause BufferOverflowException and incorrect reading.
	 */
	public static void main(String[] args) throws IOException {

		Path path = Paths.get("D:\\WorkSpace\\Docker");

		List<Path> collect = Files.list(path).filter(Files::isRegularFile).collect(Collectors.toList());

		for (Path file : collect) {
			try (FileInputStream raf = new FileInputStream(file.toFile())) {
				FileChannel channel = raf.getChannel();
				ByteBuffer buffer = ByteBuffer.allocate(1024); // 1 kb per second
				int byteread;
				// byte storing in buffer (1 kb buffer) if buffer size is full then read byet
				// from buffer with help of channel
				while ((byteread=channel.read(buffer)) != -1) {
					buffer.flip();

					while (buffer.hasRemaining()) {
						char ch = (char) buffer.get();
						System.out.print(ch);
					}
					buffer.clear();
				}
				channel.close();
			}
		}
	}
}
