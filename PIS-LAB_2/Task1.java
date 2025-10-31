import java.io.IOException;
import java.net.MalformedURLException;
import java.net.URL;
import java.net.URLConnection;
import java.util.Scanner;

public class Main {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter URL Address (For Example: http://example.com): ");
		String iURL = sc.nextLine();
		
		try {
		    URL url = new URL(iURL);
		    URLConnection conn = url.openConnection();
		    conn.setConnectTimeout(3000);
		    conn.setReadTimeout(3000);
		    conn.connect();
		    
		    String sI = conn.getHeaderField("Server");
		    if (sI != null) {
		        System.out.println("Open Web Server:");
		        System.out.println("Server: " + sI);
		    } else {
		        System.out.println("Web Server Name Not Specified!");
		    }
		} catch (MalformedURLException e) {
		    System.out.println("Invalid URL Address!");
		} catch (IOException e) {
		    System.out.println("Server Communication Error!");
		}
		
		sc.close();
	}
}