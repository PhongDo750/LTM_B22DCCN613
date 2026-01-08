import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class Main {
    public static void main(String[] args) throws Exception {
        DatagramSocket socket = new DatagramSocket();
        InetAddress address = InetAddress.getByName("203.162.10.109");
        int port = 2207;

        String studentCode = ";B22DCCN613;TmwUPg8X";
        DatagramPacket sendPacket = new DatagramPacket(studentCode.getBytes(), studentCode.length(), address, port);
        socket.send(sendPacket);

        byte[] buffer = new byte[1024];
        DatagramPacket receivePacket = new DatagramPacket(buffer, buffer.length);
        socket.receive(receivePacket);

        String dp = new String(receivePacket.getData(), 0, receivePacket.getLength());
        String[] words = dp.split(";");
        String[] nums = words[1].split(",");
        List<Integer> numsList = Arrays.stream(nums).map(Integer::parseInt).toList();

        int max = Collections.max(numsList);
        int min = Collections.min(numsList);

        String result = words[0] + ";" + max + "," + min;
        DatagramPacket resultPacket = new DatagramPacket(result.getBytes(), result.getBytes().length, address, port);
        socket.send(resultPacket);
        socket.close();
    }
}