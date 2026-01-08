import java.io.IOException;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.stream.Collectors;

public class Main {
    public static void main(String[] args) throws IOException {
        DatagramSocket socket = new DatagramSocket();
        InetAddress address = InetAddress.getByName("203.162.10.109");
        int port = 2207;

        String code = ";B22DCCN613;GZfRSu9B";
        DatagramPacket datagramPacket = new DatagramPacket(code.getBytes(), code.length(), address, port);
        socket.send(datagramPacket);

        byte[] buffer = new byte[1024];
        DatagramPacket packetReceiver = new DatagramPacket(buffer, buffer.length);
        socket.receive(packetReceiver);

        String received = new String(packetReceiver.getData(), 0, packetReceiver.getLength());
        System.out.println(received);
        String[] split = received.split(";");
        String[] numbers = split[1].split(",");
        ArrayList<Integer> numberList = (ArrayList<Integer>) Arrays.stream(numbers)
                .map(Integer::parseInt).collect(Collectors.toList());

        int numberMax = Collections.max(numberList);
        int numberMin = Collections.min(numberList);
        int secondMax = Integer.MIN_VALUE;
        int secondMin = Integer.MAX_VALUE;

        for (int i = 0; i < numberList.size(); i++) {
            if (numberList.get(i) == numberMax || numberList.get(i) == numberMin) {
                continue;
            }
            if (numberList.get(i) > secondMax) {
                secondMax = numberList.get(i);
            }

            if (numberList.get(i) < secondMin) {
                secondMin = numberList.get(i);
            }
        }

        String result = split[0] + ";" + secondMax + "," + secondMin;
        System.out.println(result);
        DatagramPacket resultPacket = new DatagramPacket(result.getBytes(), result.length(), address, port);
        socket.send(resultPacket);
        socket.close();
    }
}