import java.io.IOException;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;

public class Main {
    public static void main(String[] args) throws IOException {
        DatagramSocket socket = new DatagramSocket();
        InetAddress address = InetAddress.getByName("203.162.10.109");
        int port = 2208;

        String code = ";B22DCCN613;LgHaxxWu";
        socket.send(new DatagramPacket(code.getBytes(), code.length(), address, port));

        byte[] buf = new byte[1024];
        DatagramPacket packet = new DatagramPacket(buf, buf.length);
        socket.receive(packet);

        String msg = new String(packet.getData(), 0, packet.getLength());
        System.out.println(msg);
        String[] split = msg.split(";");
        String[] strings = split[1].split(" ");

        String result = split[0] + ";" + normalizeWord(strings);
        socket.send(new DatagramPacket(result.getBytes(), result.length(), address, port));
        socket.close();
    }

    private static String normalizeWord(String[] words) {
        StringBuilder sb = new StringBuilder();
        for (String word : words) {
            sb.append(String.valueOf(word.charAt(0)).toUpperCase());
            sb.append(word.substring(1).toLowerCase());
            sb.append(" ");
        }
        return sb.toString().trim();
    }
}