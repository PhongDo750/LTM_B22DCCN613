import TCP.Address;
import java.io.*;
import java.net.InetSocketAddress;
import java.net.Socket;

public class Main {
    public static void main(String[] args) {
        String host = "203.162.10.109";
        int port = 2209;
        String studentCode = "B22DCCN613";
        String qCode = "smzQwzLi";

        try (Socket socket = new Socket()) {
            socket.connect(new InetSocketAddress(host, port), 5000);
            socket.setSoTimeout(5000);

            ObjectOutputStream out = new ObjectOutputStream(socket.getOutputStream());
            ObjectInputStream in = new ObjectInputStream(socket.getInputStream());

            // (a) Gửi request
            String request = studentCode + ";" + qCode;
            out.writeObject(request);
            out.flush();
            System.out.println(">>> Sent: " + request);

            // (b) Nhận Address từ server
            Address addr = (Address) in.readObject();
            System.out.println(">>> Received Address: " + addr);

            // (c) Chuẩn hoá addressLine & postalCode
            String normalizedLine = normalizeAddressLine(addr.getAddressLine());
            String normalizedPostal = normalizePostalCode(addr.getPostalCode());
            System.out.println(normalizedLine);
            System.out.println(normalizedPostal);

            addr.setAddressLine(normalizedLine);
            addr.setPostalCode(normalizedPostal);

            System.out.println(">>> Normalized Address: " + addr);

            // Gửi lại server
            out.writeObject(addr);
            out.flush();
            System.out.println(">>> Sent normalized Address back to server.");

            in.close();
            out.close();
            socket.close();
            System.out.println(">>> Connection closed.");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // Chuẩn hoá addressLine
    private static String normalizeAddressLine(String s) {
        if (s == null) return "";

        s = s.replaceAll("[^a-zA-Z0-9\\s]", " ");

        s = s.trim().replaceAll("\\s+", " ");

        StringBuilder sb = new StringBuilder();
        for (String word : s.split(" ")) {
            if (word.isEmpty()) continue;
            sb.append(Character.toUpperCase(word.charAt(0)));
            if (word.length() > 1) {
                sb.append(word.substring(1).toLowerCase());
            }
            sb.append(" ");
        }
        return sb.toString().trim();
    }


    private static String normalizePostalCode(String s) {
        if (s == null) return "";
        return s.replaceAll("[^0-9\\-]", "");
    }
}
