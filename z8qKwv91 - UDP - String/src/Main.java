import java.io.IOException;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.util.Arrays;
import java.util.Comparator;

public class Main {
    public static void main(String[] args) throws IOException {
        DatagramSocket socket = new DatagramSocket();
        InetAddress address = InetAddress.getByName("203.162.10.109");
        int port = 2208;

        //(a) send data
        String code = ";B22DCCN613;z8qKwv91";
        DatagramPacket packet = new DatagramPacket(code.getBytes(), code.length(), address, port);
        socket.send(packet);

        //(b) receive data
        byte[] buffer = new byte[1024];
        DatagramPacket receivePacket = new DatagramPacket(buffer, buffer.length);
        socket.receive(receivePacket);
        String received = new String(receivePacket.getData(), 0, receivePacket.getLength());
        System.out.println(received);

        //(c)
        String[] dataSplit = received.split(";");
        String[] dataSplit2 = dataSplit[1].split(" ");
        String sendData = dataSplit[0] + ";" + standardString(dataSplit2);
        System.out.println(sendData);
        socket.send(new DatagramPacket(sendData.getBytes(), sendData.length(), address, port));
    }

    private static String standardString(String[] words) {
        String[] result = Arrays.stream(words).sorted(
                Comparator.reverseOrder()
        ).toArray(String[]::new);
        return String.join(",", result);
    }
}