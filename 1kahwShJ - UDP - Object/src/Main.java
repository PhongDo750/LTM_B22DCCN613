import UDP.Book;

import java.io.*;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;

public class Main {
    public static void main(String[] args) throws IOException, ClassNotFoundException {
        DatagramSocket socket = new DatagramSocket();
        InetAddress inetAddress = InetAddress.getByName("203.162.10.109");
        int port = 2209;

        //(a)
        String data = ";B22DCCN613;1kahwShJ";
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
        Book book = (Book) objectInputStream.readObject();
        System.out.println("Book: " + book);

        book.setTitle(standardTitle(book.getTitle()));
        book.setAuthor(standardAuthor(book.getAuthor()));
        book.setIsbn(standardISBN(book.getIsbn()));
        book.setPublishDate(standardYear(book.getPublishDate()));

        System.out.println("Book : " + book);

        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        ObjectOutputStream objectOutputStream = new ObjectOutputStream(byteArrayOutputStream);
        objectOutputStream.writeObject(book);
        objectOutputStream.flush();

        byte[] employeeData = byteArrayOutputStream.toByteArray();
        byte[] responseData = new byte[8+employeeData.length];
        System.arraycopy(requestId.getBytes(), 0, responseData, 0, 8);
        System.arraycopy(employeeData, 0, responseData, 8, employeeData.length);

        DatagramPacket responsePacket = new DatagramPacket(responseData, responseData.length, inetAddress, port);
        socket.send(responsePacket);

        socket.close();

    }

    private static String standardTitle(String title) {
        String[] words = title.split(" ");
        StringBuilder sb = new StringBuilder();
        for (String word : words) {
            sb.append(Character.toUpperCase(word.charAt(0)));
            sb.append(word.substring(1).toLowerCase());
            sb.append(" ");
        }
        return sb.toString().trim();
    }

    private static String standardAuthor(String author) {
        String[] words = author.split(" ");
        StringBuilder sb = new StringBuilder();
        sb.append(words[0].toUpperCase() + ", ");
        for (int i = 1; i < words.length; i++) {
           sb.append(Character.toUpperCase(words[i].charAt(0)));
           sb.append(words[i].substring(1).toLowerCase() + " ");
        }
        return sb.toString().trim();
    }

    private static String standardISBN(String ISBN) {
        StringBuilder sb = new StringBuilder();
        return sb.append(
                ISBN.substring(0, 3) + "-" +
                        ISBN.substring(3, 4) + "-" +
                        ISBN.substring(4, 6) + "-" +
                        ISBN.substring(6, 12) + "-" +
                        ISBN.substring(12)
        ).toString();
    }

    private static String standardYear(String year) {
        StringBuilder sb = new StringBuilder();
        String[] words = year.split("-");
        return sb.append(words[1] +"/" + words[2]).toString();
    }
}