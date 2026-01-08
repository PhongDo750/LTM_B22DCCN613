import UDP.Book;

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

        String studentCode = ";B22DCCN613;PSOThrwk";
        DatagramPacket sendPacket = new DatagramPacket(studentCode.getBytes(), studentCode.length(), address, port);
        socket.send(sendPacket);

        byte[] buffer = new byte[1024];
        DatagramPacket receivePacket = new DatagramPacket(buffer, buffer.length);
        socket.receive(receivePacket);

        String requestId = new String(receivePacket.getData(), 0, 8);
        System.out.println(requestId);
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(receivePacket.getData(), 8, receivePacket.getLength() - 8);
        ObjectInputStream objectInputStream = new ObjectInputStream(byteArrayInputStream);
        Book book = (Book) objectInputStream.readObject();

        book.setTitle(normalizeTitle(book.getTitle()));
        book.setAuthor(normalizeAuthor(book.getAuthor()));
        book.setIsbn(normalizeISBN(book.getIsbn()));
        book.setPublishDate(normalizePublishDate(book.getPublishDate()));

        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        ObjectOutputStream objectOutputStream = new ObjectOutputStream(byteArrayOutputStream);
        objectOutputStream.writeObject(book);
        objectOutputStream.close();

        byte[] bookBytes = byteArrayOutputStream.toByteArray();
        byte[] responseData = new byte[bookBytes.length + 8];
        System.arraycopy(requestId.getBytes(), 0, responseData, 0, 8);
        System.arraycopy(bookBytes, 0, responseData, 8, bookBytes.length);

        DatagramPacket resultPacket = new DatagramPacket(responseData, responseData.length, address, port);
        socket.send(resultPacket);
        socket.close();

    }

    private static String normalizeTitle(String title) {
        StringBuilder stringBuilder = new StringBuilder();
        String[] words = title.split(" ");
        for (String word : words) {
            stringBuilder.append(String.valueOf(word.charAt(0)).toUpperCase());
            stringBuilder.append(word.substring(1).toLowerCase());
            stringBuilder.append(" ");
        }
        return stringBuilder.toString().trim();
    }

    private static String normalizeAuthor(String author) {
        StringBuilder stringBuilder = new StringBuilder();
        String[] words = author.split(" ");
        stringBuilder.append(words[0].toUpperCase() + ", ");
        for (int i = 1; i < words.length; i++) {
            stringBuilder.append(String.valueOf(words[i].charAt(0)).toUpperCase());
            stringBuilder.append(words[i].substring(1).toLowerCase());
            stringBuilder.append(" ");
        }
        return stringBuilder.toString().trim();
    }

    private static String normalizeISBN(String ISBN) {
        return ISBN.substring(0, 3) + "-" + ISBN.substring(3, 4) + "-" + ISBN.substring(4, 6) + "-" + ISBN.substring(6, 12) + "-" + ISBN.substring(12);
    }

    private static String normalizePublishDate(String publishDate) {
        StringBuilder stringBuilder = new StringBuilder();
        String[] words = publishDate.split("-");
        return words[1] + "/" + words[0];
    }
}