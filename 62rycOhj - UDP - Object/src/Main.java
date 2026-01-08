import UDP.Customer;

import java.io.*;
import java.net.*;

public class Main {
    public static void main(String[] args) throws IOException, ClassNotFoundException {
        DatagramSocket socket = new DatagramSocket();
        InetAddress inetAddress = InetAddress.getByName("203.162.10.109");
        int port = 2209;

        //(a)
        String data = ";B22DCCN613;62rycOhj";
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
        Customer customer = (Customer) objectInputStream.readObject();
        System.out.println("Customer: " + customer);

        customer.setUserName(standardUserName(customer.getName()));
        customer.setName(standardName(customer.getName()));
        customer.setDayOfBirth(standardDayOfBirth(customer.getDayOfBirth()));
        System.out.println("Customer: " + customer);

        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        ObjectOutputStream objectOutputStream = new ObjectOutputStream(byteArrayOutputStream);
        objectOutputStream.writeObject(customer);
        objectOutputStream.flush();

        byte[] customerData = byteArrayOutputStream.toByteArray();
        byte[] responseData = new byte[8+customerData.length];
        System.arraycopy(requestId.getBytes(), 0, responseData, 0, 8);
        System.arraycopy(customerData, 0, responseData, 8, customerData.length);

        DatagramPacket responsePacket = new DatagramPacket(responseData, responseData.length, inetAddress, port);
        socket.send(responsePacket);

        socket.close();

    }

    private static String standardName(String name) {
        String[] words = name.split(" ");
        StringBuilder sb = new StringBuilder();
        sb.append(words[words.length - 1].toUpperCase() + ", ");
        for (int i = 0; i < words.length - 1; i++) {
            sb.append(Character.toUpperCase(words[i].charAt(0)));
            sb.append(words[i].substring(1).toLowerCase());
            sb.append(" ");
        }
        return sb.toString().trim();
    }

    private static String standardDayOfBirth(String dayOfBirth) {
        String[] words = dayOfBirth.split("-");
        StringBuilder sb = new StringBuilder();
        sb.append(words[1]).append("/").append(words[0]).append("/").append(words[2]);
        return sb.toString().trim();
    }

    private static String standardUserName(String userName) {
        String[] words = userName.split(" ");
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < words.length - 1; i++) {
            sb.append(Character.toLowerCase(words[i].charAt(0)));
        }
        sb.append(words[words.length - 1].toLowerCase());
        return sb.toString().trim();
    }
}