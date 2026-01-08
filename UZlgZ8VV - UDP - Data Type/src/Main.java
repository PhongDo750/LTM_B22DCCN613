import java.io.IOException;
import java.net.*;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.stream.Collectors;

public class Main {
    public static void main(String[] args) throws IOException {
        DatagramSocket socket = new DatagramSocket();
        InetAddress address = InetAddress.getByName("203.162.10.109");
        int port = 2207;

        //(a) send data
        String code = ";B22DCCN613;UZlgZ8VV";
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
        String[] dataSplit2 = dataSplit[1].split(",");
        ArrayList<Integer> integerArrayList = new ArrayList<>(Arrays.stream(dataSplit2)
                .map(Integer::parseInt)
                .collect(Collectors.toList()));

        Integer min = Collections.min(integerArrayList);
        Integer max = Collections.max(integerArrayList);

        String sendData = dataSplit[0] + ";" + max + "," + min;
        System.out.println(sendData);
        socket.send(new DatagramPacket(sendData.getBytes(), sendData.length(), address, port));
    }
}