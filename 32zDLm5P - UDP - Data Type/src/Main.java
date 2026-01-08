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

        //(a) send data
        String code = ";B22DCCN613;32zDLm5P";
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
        BigInteger a = new BigInteger(dataSplit[1]);
        BigInteger b = new BigInteger(dataSplit[2]);

        BigInteger c = a.add(b);
        BigInteger d = a.subtract(b);

        String sendData = dataSplit[0] + ";" + c + "," + d;
        socket.send(new DatagramPacket(sendData.getBytes(), sendData.length(), address, port));
    }
}