package utilities;

public class WaitHelper {
	 public static void waitTime() {
	        try {
	            Thread.sleep(10000); 
	        } catch (InterruptedException e) {
	            e.printStackTrace();
	        }
	    }
}
