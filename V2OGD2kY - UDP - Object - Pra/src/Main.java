import UDP.Product;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;

public class Main {
    public static void main(String[] args) throws Exception {
        DatagramSocket socket = new DatagramSocket();
        InetAddress address = InetAddress.getByName("203.162.10.109");
        int port = 2209;

        String code = ";B22DCCN613;V2OGD2kY";
        socket.send(new DatagramPacket(code.getBytes(), code.length(), address, port));

        byte[] buf = new byte[1024];
        DatagramPacket packet = new DatagramPacket(buf, buf.length);
        socket.receive(packet);

        String requestId = new String(packet.getData(), 0, 8);
        System.out.println("requestId : " + requestId);

        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(packet.getData(), 8, packet.getLength() - 8);
        ObjectInputStream objectInputStream = new ObjectInputStream(byteArrayInputStream);
        Product product = (Product) objectInputStream.readObject();
        System.out.println(product);

        product.setName(normalizeName(product.getName()));
        product.setQuantity(normalizeQuantity(product.getQuantity()));

        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        ObjectOutputStream objectOutputStream = new ObjectOutputStream(byteArrayOutputStream);
        objectOutputStream.writeObject(product);
        objectOutputStream.flush();

        byte[] productData = byteArrayOutputStream.toByteArray();
        byte[] responseData = new byte[productData.length + 8];
        System.arraycopy(requestId.getBytes(), 0, responseData, 0, 8);
        System.arraycopy(productData, 0, responseData, 8, productData.length);

        socket.send(new DatagramPacket(responseData, responseData.length, address, port));
        socket.close();
    }

    private static String normalizeName(String name) {
        StringBuilder stringBuilder = new StringBuilder();
        String[] words = name.trim().split("\\s+");
        for (int i = 1; i < words.length - 1; i++) {
            stringBuilder.append(words[i]);
            stringBuilder.append(" ");
        }
        stringBuilder.append(words[0]);
        stringBuilder.insert(0, words[words.length - 1] + " ");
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