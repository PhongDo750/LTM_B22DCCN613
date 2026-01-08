import UDP.Product;

import java.io.*;
import java.net.*;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class Main {
    public static void main(String[] args) throws IOException, ClassNotFoundException {
        DatagramSocket socket = new DatagramSocket();
        InetAddress inetAddress = InetAddress.getByName("203.162.10.109");
        int port = 2209;

        //(a) send data
        String data = ";B22DCCN613;V2OGD2kY";
        DatagramPacket datagramPacket = new DatagramPacket(data.getBytes(), data.length(), inetAddress, port);
        socket.send(datagramPacket);

        //(b)
        byte[] buffer = new byte[1024];
        DatagramPacket receivePacket = new DatagramPacket(buffer, buffer.length);
        socket.receive(receivePacket);

        String requestId = new String(receivePacket.getData(), 0, 8);
        System.out.println("requestId: " + requestId);

        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(buffer, 8, buffer.length - 8);
        ObjectInputStream objectInputStream = new ObjectInputStream(byteArrayInputStream);
        Product product = (Product) objectInputStream.readObject();
        System.out.println("product: " + product);

        product.setName(standardName(product.getName()));
        product.setQuantity(standardQuantity(product.getQuantity()));
        System.out.println("product: " + product);

        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        ObjectOutputStream objectOutputStream = new ObjectOutputStream(byteArrayOutputStream);
        objectOutputStream.writeObject(product);
        objectOutputStream.flush();


        byte[] productData = byteArrayOutputStream.toByteArray();
        byte[] responseData = new byte[8+productData.length];
        System.arraycopy(requestId.getBytes(), 0, responseData, 0, 8);
        System.arraycopy(productData, 0, responseData, 8, productData.length);

        DatagramPacket responsePacket = new DatagramPacket(responseData, responseData.length, inetAddress, port);
        socket.send(responsePacket);

        socket.close();
    }

    private static String standardName(String name) {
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

    private static int standardQuantity(int quantity) {
        StringBuilder stringBuilder = new StringBuilder();
        while (quantity > 0) {
            stringBuilder.append(quantity % 10);
            quantity /= 10;
        }
        return Integer.parseInt(stringBuilder.toString());
    }
}