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

        //(a) send data
        String code = ";B22DCCN613;GZfRSu9B";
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

        Integer minSecond = Integer.MAX_VALUE;
        Integer maxSecond = Integer.MIN_VALUE;

        for(int i = 0; i < integerArrayList.size(); i++) {
            if (integerArrayList.get(i) > min) {
                if (integerArrayList.get(i) < minSecond) {
                    minSecond = integerArrayList.get(i);
                }
            }

            if (integerArrayList.get(i) < max) {
                if (integerArrayList.get(i) > maxSecond) {
                    maxSecond = integerArrayList.get(i);
                }
            }
        }

        System.out.println(min + " " + max);
        System.out.println(minSecond + " " + maxSecond);

        String sendData = dataSplit[0] + ";" + maxSecond + "," + minSecond;
        socket.send(new DatagramPacket(sendData.getBytes(), sendData.length(), address, port));
    }
}