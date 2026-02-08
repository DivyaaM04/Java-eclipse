package ds;

public class divz2 {
	public static void main(String [] args)
	{
	 System.out.println("Enter number");
	 for( int i=1;i<=15;i++)
	 {
      if(i%3==0&&i%5==0) {
    	  System.out.println("buzz,muzz");
      }
      else if(i%3==0)
      {
    	  System.out.println("Buzz");
    	  
      }
      else if(i%5==0)
      {
    	  System.out.println("Muzz");
      }
    	  else {
    		  System.out.println(i);
    	  }
    	  
      }
	 }
	}


