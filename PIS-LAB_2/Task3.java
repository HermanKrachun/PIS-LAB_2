import java.io.IOException;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.util.Scanner;

public class Main {
    public static boolean isPO(String host, int port, int toM) {
        try (Socket socket = new Socket()) {
            socket.connect(new InetSocketAddress(host, port), toM);
            return true;
        } catch (IOException e) {
            return false;
        }
    }
    
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		System.out.print("Enter Host (For Example: example.com): ");
		String host = sc.nextLine();
		
		System.out.print("Enter Start Port: ");
		int sP = sc.nextInt();
		
		System.out.print("Enter End Port: ");
		int eP = sc.nextInt();
		
		System.out.println("\nPort Scanning From " + sP + " to " + eP + " in Host: " + host);
		System.out.println("------------------------------------------------");
		
		for (int port = sP; port <= eP; port++) {
		    boolean open = isPO(host, port, 200);
		    String status = open ? "Opened" : "Closed";
		    System.out.printf("Port %d: %s%n", port, status);
		}
		
		sc.close();
	}
}