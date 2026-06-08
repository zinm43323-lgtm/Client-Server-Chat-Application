import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;
import java.util.Scanner;

public class ChatClient {

    public static void main(String[] args) {
        try {
            Registry registry = LocateRegistry.getRegistry("localhost", 1099);
            ChatInterface chat = (ChatInterface) registry.lookup("ChatService");

            Scanner sc = new Scanner(System.in);
            System.out.println("Enter message (type 'exit' to quit):");

            while (true) {
                String msg = sc.nextLine();
                if (msg.equalsIgnoreCase("exit")) {
                    break;
                }
                chat.sendMessage(msg);
            }

            sc.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}