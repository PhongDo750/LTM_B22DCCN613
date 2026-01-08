import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.util.Arrays;
import java.util.Comparator;

public class Main {
    public static void main(String[] args) throws Exception {
        DatagramSocket socket = new DatagramSocket();
        InetAddress address = InetAddress.getByName("203.162.10.109");
        int port = 2208;

        String code = ";B22DCCN613;z8qKwv91";
        socket.send(new DatagramPacket(code.getBytes(), code.length(), address, port));

        byte[] buf = new byte[1024];
        DatagramPacket packet = new DatagramPacket(buf, buf.length);
        socket.receive(packet);

        String msg = new String(packet.getData(), 0, packet.getLength());
        System.out.println(msg);
        String[] split = msg.split(";");
        String[] strings = split[1].split(" ");

        String[] processString = Arrays.stream(strings)
                .sorted(String.CASE_INSENSITIVE_ORDER.reversed()).toArray(String[]::new);
        String resultString = String.join(",", processString);
        String result = split[0] + ";" + resultString;
        System.out.println(result);
        socket.send(new DatagramPacket(result.getBytes(), result.getBytes().length, address, port));
        socket.close();
    }
}