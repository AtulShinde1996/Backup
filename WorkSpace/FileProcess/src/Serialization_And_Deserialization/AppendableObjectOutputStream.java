package Serialization_And_Deserialization;

import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectOutputStream;

public class AppendableObjectOutputStream extends ObjectOutputStream{

	public AppendableObjectOutputStream(FileOutputStream out) throws IOException {
		super(out);
		// TODO Auto-generated constructor stub
	}

	  @Override
	    protected void writeStreamHeader() throws IOException {
	        // Do nothing → skips header
	    }
}
