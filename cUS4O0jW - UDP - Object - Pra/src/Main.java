import UDP.Student;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;

public class Main {
    public static void main(String[] args) throws Exception {
        DatagramSocket socket = new DatagramSocket();
        InetAddress address = InetAddress.getByName("203.162.10.109");
        int port = 2209;

        String code = ";B22DCCN613;cUS4O0jW";
        socket.send(new DatagramPacket(code.getBytes(), code.length(), address, port));

        byte[] buf = new byte[1024];
        DatagramPacket packet = new DatagramPacket(buf, buf.length);
        socket.receive(packet);

        String requestId = new String(packet.getData(), 0, 8);

        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(packet.getData(), 8, packet.getLength() - 8);
        ObjectInputStream objectInputStream = new ObjectInputStream(byteArrayInputStream);
        Student student = (Student) objectInputStream.readObject();

        student.setEmail(normalizeEmail(student.getName()));
        student.setName(normalizeName(student.getName()));

        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        ObjectOutputStream objectOutputStream = new ObjectOutputStream(byteArrayOutputStream);
        objectOutputStream.writeObject(student);
        objectOutputStream.flush();

        byte[] studentData = byteArrayOutputStream.toByteArray();
        byte[] responseData = new byte[studentData.length + 8];
        System.arraycopy(requestId.getBytes(), 0, responseData, 0, 8);
        System.arraycopy(studentData, 0, responseData, 8, studentData.length);
        socket.send(new DatagramPacket(responseData, responseData.length, address, port));
        socket.close();
    }

    private static String normalizeName(String name) {
        StringBuilder sb = new StringBuilder();
        String[] words = name.split(" ");
        for (String word : words) {
            sb.append(String.valueOf(word.charAt(0)).toUpperCase());
            sb.append(word.substring(1).toLowerCase());
            sb.append(" ");
        }
        return sb.toString().trim();
    }

    private static String normalizeEmail(String name) {
        StringBuilder sb = new StringBuilder();
        String[] words = name.split(" ");
        sb.append(words[words.length - 1].toLowerCase());
        for (int i = 0; i < words.length - 1; i++) {
            sb.append(String.valueOf(words[i].charAt(0)).toLowerCase());
        }
        sb.append("@ptit.edu.vn");
        return sb.toString();
    }
}