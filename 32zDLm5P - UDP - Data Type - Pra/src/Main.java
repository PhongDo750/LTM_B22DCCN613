import java.io.IOException;
import java.math.BigInteger;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;

public class Main {
    public static void main(String[] args) throws IOException {
        DatagramSocket socket = new DatagramSocket();
        InetAddress address = InetAddress.getByName("203.162.10.109");
        int port = 2207;

        String code  = ";B22DCCN613;32zDLm5P";
        DatagramPacket sendPacket = new DatagramPacket(code.getBytes(), code.length(), address, port);
        socket.send(sendPacket);

        byte[] buffer = new byte[1024];
        DatagramPacket receivePacket = new DatagramPacket(buffer, buffer.length);
        socket.receive(receivePacket);

        String received = new String(receivePacket.getData(), 0, receivePacket.getLength());
        System.out.println(received);
        String[] strings = received.split(";");

        BigInteger a = new BigInteger(strings[1]);
        BigInteger b = new BigInteger(strings[2]);
        BigInteger sum = a.add(b);
        BigInteger sub = a.subtract(b);

        String result = strings[0] + ";" + sum + "," + sub;
        System.out.println(result);
        socket.send(new DatagramPacket(result.getBytes(), result.getBytes().length, address, port));
        socket.close();
    }
}