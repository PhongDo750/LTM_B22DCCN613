import TCP.Laptop;

import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.net.Socket;

public class Main {
    public static void main(String[] args) throws Exception {
        Socket socket = new Socket("203.162.10.109", 2209);
        ObjectOutputStream out = new ObjectOutputStream(socket.getOutputStream());
        ObjectInputStream in  = new ObjectInputStream(socket.getInputStream());

        String studentCode = "B22DCCN613;JYfXtNHH";
        out.writeObject(studentCode);
        out.flush();

        Laptop laptop = (Laptop) in.readObject();
        laptop.setName(normalizeName(laptop.getName()));
        laptop.setQuantity(normalizeQuantity(laptop.getQuantity()));

        out.writeObject(laptop);
        out.flush();

        in.close();
        out.close();
        socket.close();
    }

    private static String normalizeName(String name) {
        String[] words = name.split(" ");
        StringBuilder sb = new StringBuilder();
        sb.append(words[words.length - 1] + " ");
        for (int i = 1; i < words.length - 1; i++) {
            sb.append(words[i] + " ");
        }
        sb.append(words[0]);
        return sb.toString();
    }

    private static int normalizeQuantity(int quantity) {
        StringBuilder stringBuilder = new StringBuilder();
        while (quantity > 0) {
            stringBuilder.append(quantity % 10);
            quantity /= 10;
        }
        return Integer.parseInt(stringBuilder.toString());
    }
}