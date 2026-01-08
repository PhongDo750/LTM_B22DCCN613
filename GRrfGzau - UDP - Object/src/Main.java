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

        String studentCode = ";B22DCCN613;GRrfGzau";
        DatagramPacket datagramPacket = new DatagramPacket(studentCode.getBytes(), studentCode.length(), address, port);
        socket.send(datagramPacket);

        byte[] buffer = new byte[1024];
        DatagramPacket dp = new DatagramPacket(buffer, buffer.length);
        socket.receive(dp);

        String requestId = new String(dp.getData(), 0, 8);

        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(buffer, 8, dp.getLength() - 8);
        ObjectInputStream objectInputStream = new ObjectInputStream(byteArrayInputStream);
        Product product = (Product) objectInputStream.readObject();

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

        DatagramPacket senderPacket = new DatagramPacket(responseData, responseData.length, address, port);
        socket.send(senderPacket);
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