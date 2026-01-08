import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;

public class Main {
    public static void main(String[] args) throws Exception {
        DatagramSocket socket = new DatagramSocket();
        InetAddress address = InetAddress.getByName("203.162.10.109");
        int port = 2207;

        String studentCode = ";B22DCCN613;ko2eFk9p";
        DatagramPacket datagramPacket = new DatagramPacket(studentCode.getBytes(), studentCode.length(), address, port);
        socket.send(datagramPacket);

        byte[] buffer = new byte[1024];
        DatagramPacket dp = new DatagramPacket(buffer, buffer.length);
        socket.receive(dp);

        String str = new String(dp.getData(), 0, dp.getLength());
        String[] words = str.split(";");
        int sum = 0;
        for (int i = 0; i < words[1].length(); i++) {
            sum += Integer.parseInt(String.valueOf(words[1].charAt(i)));
        }

        String result = words[0] + ";" + sum;

        DatagramPacket senderPacket = new DatagramPacket(result.getBytes(), result.length(), address, port);
        socket.send(senderPacket);
        socket.close();
    }
}