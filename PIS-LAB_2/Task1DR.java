import java.io.IOException;
import java.net.MalformedURLException;
import java.net.URL;
import java.net.URLConnection;

public class Main {
	public static void main(String[] args) {
		String[] urls = {
		    "https://www.tu-sofia.bg",
		    "http://www.tu-varna.bg",
		    "https://www.uni-ruse.bg",
		    "https://www.yahoo.com",
		    "https://www.twitter.com",
		    "https://www.google.com",
		    "https://www.nasa.gov",
		    "https://www.intel.com",
		    "https://www.fbi.gov"
		};
		
		System.out.printf("%-30s %-25s %-10s%n", "Host", "Server", "HTTPS");
		System.out.println("---------------------------------------------------------------");
		
		for (String address : urls) {
    		try {
    		    URL url = new URL(address);
    		    URLConnection conn = url.openConnection();
    		    conn.setConnectTimeout(3000);
    		    conn.setReadTimeout(3000);
    		    conn.connect();
    		    
    		    String host = url.getHost();
    		    String sH = conn.getHeaderField("Server");
    		    String proto = url.getProtocol().equalsIgnoreCase("https") ? "Yes" : "No";
    		    
    		    System.out.printf("%-30s %-25s %-10s%n", host, sH != null ? sH : "(no Data)", proto);
    		} catch (MalformedURLException e) {
    		    System.out.println("Invalid URL Address!");
    		} catch (IOException e) {
    		    System.out.println("Server Communication Error!");
    		}
		}
	}
}