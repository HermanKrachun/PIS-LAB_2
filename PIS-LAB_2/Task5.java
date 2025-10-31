import java.io.IOException;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.util.Scanner;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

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
		
		System.out.print("Enter Number of Threads (For Example: 10): ");
		int tC = sc.nextInt();
		
		System.out.println("\nPort Scanning From " + sP + " to " + eP + " in Host: " + host);
		System.out.println("------------------------------------------------");
		
		ExecutorService exe = Executors.newFixedThreadPool(tC);
		
		for (int port = sP; port <= eP; port++) {
		    final int cP = port;
		    exe.submit(() -> {
		       boolean open = isPO(host, cP, 200);
		       String status = open ? "Opened" : "Closed";
		       System.out.printf("Port %d: %s%n", cP, status);
		    });
		}
		
		exe.shutdown();
		sc.close();
	}
}