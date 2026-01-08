import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;

public class Main {
    public static void main(String[] args) throws Exception {
        DatagramSocket socket = new DatagramSocket();
        InetAddress address = InetAddress.getByName("203.162.10.109");
        int port = 2208;

        String studentCode = ";B22DCCN613;OqGiJlrs";
        DatagramPacket sendPacket = new DatagramPacket(studentCode.getBytes(), studentCode.length(), address, port);
        socket.send(sendPacket);

        byte[] buffer = new byte[1024];
        DatagramPacket receivePacket = new DatagramPacket(buffer, buffer.length);
        socket.receive(receivePacket);

        String received = new String(receivePacket.getData(), 0, receivePacket.getLength());
        String[] arrayWord = received.split(";");
        System.out.println(arrayWord[1]);
        String[] words = arrayWord[1].split(" ");

        StringBuilder stringBuilder = new StringBuilder();
        for (String word : words) {
            stringBuilder.append(String.valueOf(word.charAt(0)).toUpperCase());
            stringBuilder.append(word.substring(1).toLowerCase());
            stringBuilder.append(" ");
        }

        String result = arrayWord[0] + ";" + stringBuilder.toString();
        System.out.println(result);

        DatagramPacket resultPacket = new DatagramPacket(result.getBytes(), result.getBytes().length, address, port);
        socket.send(resultPacket);

        socket.close();
    }
}