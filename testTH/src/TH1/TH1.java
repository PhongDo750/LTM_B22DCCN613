package TH1;

import UDP.Book;
import base.UDPBase;

import java.io.IOException;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.util.HashMap;

public class TH1 extends UDPBase {

    public TH1(DatagramSocket socket, int port, InetAddress address) {
        super(socket, port, address);
    }


    @Override
    public void execute() throws IOException, ClassNotFoundException {
        HashMap<String, Object> map = (HashMap<String, Object>) receiveObject(";B22DCCN613;1kahwShJ");
        String requestId = map.keySet().iterator().next();
        Book book = (Book) map.get(requestId);

        book.setTitle(normalizeTitle(book.getTitle()));
        book.setAuthor(normalizeAuthor(book.getAuthor()));
        book.setIsbn(normalizeISBN(book.getIsbn()));
        book.setPublishDate(normalizePublishDate(book.getPublishDate()));

        sendMessage(0, requestId, book, null);
    }

    public String normalizeTitle(String title) {
        StringBuilder stringBuilder = new StringBuilder();
        String[] words = title.split(" ");
        for (String word : words) {
            stringBuilder.append(String.valueOf(word.charAt(0)).toUpperCase());
            stringBuilder.append(word.substring(1).toLowerCase());
            stringBuilder.append(" ");
        }
        return stringBuilder.toString().trim();
    }

    public String normalizeAuthor(String author) {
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

    public String normalizeISBN(String ISBN) {
        return ISBN.substring(0, 3) + "-"
                + ISBN.substring(3, 4) + "-" +
                ISBN.substring(4, 6) + "-" + ISBN.substring(6,12) + "-" + ISBN.substring(12);
    }

    public String normalizePublishDate(String publishDate) {
        StringBuilder sb = new StringBuilder();
        String[] words = publishDate.split("-");
        return sb.append(words[1] +"/" + words[2]).toString();
    }
}
