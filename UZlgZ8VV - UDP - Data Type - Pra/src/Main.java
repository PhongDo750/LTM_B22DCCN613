import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.stream.Collectors;

public class Main {
    public static void main(String[] args) throws Exception {
        DatagramSocket socket = new DatagramSocket();
        InetAddress address = InetAddress.getByName("203.162.10.109");
        int port = 2207;

        String code = ";B22DCCN613;UZlgZ8VV";
        DatagramPacket packet = new DatagramPacket(code.getBytes(), code.length(), address, port);
        socket.send(packet);

        byte[] buffer = new byte[1024];
        DatagramPacket packetReceiver = new DatagramPacket(buffer, buffer.length);
        socket.receive(packetReceiver);

        String received = new String(packetReceiver.getData(), 0, packetReceiver.getLength());
        System.out.println(received);
        String[] stringArray = received.split(";");
        String[] numbers = stringArray[1].split(",");
        ArrayList<Integer> numberList = (ArrayList<Integer>) Arrays.stream(numbers)
                .map(Integer::parseInt).collect(Collectors.toList());

        int numberMax = Collections.max(numberList);
        int numberMin = Collections.min(numberList);

        String result = stringArray[0] + ";" + numberMax + "," + numberMin;
        DatagramPacket resultPacket = new DatagramPacket(result.getBytes(), result.length(), address, port);
        socket.send(resultPacket);
        socket.close();
    }
}