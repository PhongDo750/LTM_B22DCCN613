import java.io.IOException;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;

public class Main {
    public static void main(String[] args) throws IOException {
        DatagramSocket socket = new DatagramSocket();
        InetAddress address = InetAddress.getByName("203.162.10.109");
        int port = 2208;

        //(a) send data
        String code = ";B22DCCN613;LgHaxxWu";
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
        socket.send(new DatagramPacket(sendData.getBytes(), sendData.length(), address, port));
    }

    private static String standardString(String[] words) {
        StringBuilder sb = new StringBuilder();
        for (String word : words) {
            for (int i = 0; i < word.length(); i++) {
                if (i == 0) {
                    sb.append(String.valueOf(word.charAt(i)).toUpperCase());
                } else {
                    sb.append(String.valueOf(word.charAt(i)).toLowerCase());
                }
            }
            sb.append(" ");
        }
        return sb.toString().trim();
    }
}