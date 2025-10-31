import java.io.IOException;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.util.Scanner;

public class Main {
    public static boolean isSR(String host, int port, int toM) {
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
		
		System.out.print("Enter Port (For Example: 80 For HTTP, 443 For HTTPS): ");
		int port = sc.nextInt();
		
		boolean run = isSR(host, port, 3000);
		
		if (run) {
		    System.out.printf("The Service of %s:%d is Available.%n", host, port);
		} else {
		    System.out.printf("The Service of %s:%d Not Available or Not Started.%n", host, port);
		}
		
		sc.close();
	}
}