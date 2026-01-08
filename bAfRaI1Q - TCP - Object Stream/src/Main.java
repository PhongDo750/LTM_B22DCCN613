import TCP.Laptop;

import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.net.Socket;

public class Main {
    public static void main(String[] args) throws Exception {
        Socket socket = new Socket("203.162.10.109", 2209);
        ObjectOutputStream out = new ObjectOutputStream(socket.getOutputStream());
        ObjectInputStream in  = new ObjectInputStream(socket.getInputStream());

        String studentCode = "B22DCCN613;bAfRaI1Q";
        out.writeObject(studentCode);
        out.flush();

        Laptop laptop = (Laptop) in.readObject();
        laptop.setName(normalizeName(laptop.getName()));
        laptop.setQuantity(normalizeQuantity(laptop.getQuantity()));

        out.writeObject(laptop);
        out.flush();

        out.close();
        in.close();
        socket.close();
    }

    private static String normalizeName(String name) {
        StringBuilder stringBuilder = new StringBuilder();
        String[] words = name.split(" ");
        stringBuilder.append(words[words.length - 1] + " ");
        for (int i = 1; i < words.length - 1; i++) {
            stringBuilder.append(words[i] + " ");
        }
        stringBuilder.append(words[0]);
        return stringBuilder.toString().trim();
    }

    private static int normalizeQuantity(int quantity) {
        String result = "";
        while (quantity > 0) {
            result += quantity % 10;
            quantity /= 10;
        }
        return Integer.parseInt(result);
    }
}