package Interview_Code;

public class Demo {
	
    public static void main(String[] args) {
      String str21 ="chetan123";
      char ch1[] = str21.toCharArray();
      int Count = 0;
      for(int i=0; i < ch1.length; i++)
      {
          if(ch1[i] >= '0' && ch1[i] <= '9')
          {
        	  Count += ch1[i] - '0';
          }
      }
      if(Count < 0)
      {
          System.out.println("Number not available");
      }
      else{
          System.out.println(Count);
      }
    }
}


