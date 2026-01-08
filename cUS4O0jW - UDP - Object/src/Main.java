import UDP.Student;

import java.io.*;
import java.net.*;

public class Main {
    public static void main(String[] args) throws IOException, ClassNotFoundException {
        DatagramSocket socket = new DatagramSocket();
        InetAddress inetAddress = InetAddress.getByName("203.162.10.109");
        int port = 2209;

        // (a) Gửi thông điệp chứa mã sinh viên và mã câu hỏi
        String code = ";B22DCCN613;cUS4O0jW";
        DatagramPacket sendPacket = new DatagramPacket(code.getBytes(), code.length(), inetAddress, port);
        socket.send(sendPacket);

        // (b) Nhận thông điệp từ server
        byte[] buffer = new byte[1024];
        DatagramPacket receivePacket = new DatagramPacket(buffer, buffer.length);
        socket.receive(receivePacket);

        // Trích xuất requestId và đối tượng Student
        byte[] data = receivePacket.getData();
        String requestId = new String(data, 0, 8);
        System.out.println("requestId : " + requestId);

        ByteArrayInputStream bais = new ByteArrayInputStream(data, 8, receivePacket.getLength() - 8);
        ObjectInputStream inputStream = new ObjectInputStream(bais);
        Student student = (Student) inputStream.readObject();
        System.out.println("Student (trước khi xử lý): " + student);

        // (c) Chuẩn hóa và cập nhật thông tin Student
        String standardizedName = standardName(student.getName());
        student.setName(standardizedName);
        student.setEmail(standardEmail(standardizedName));
        System.out.println("Student (sau khi xử lý): " + student);

        // Gửi thông điệp chứa đối tượng đã được xử lý
        ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
        ObjectOutputStream objectOutputStream = new ObjectOutputStream(outputStream);
        objectOutputStream.writeObject(student);
        objectOutputStream.flush();

        byte[] studentData = outputStream.toByteArray();
        byte[] responseData = new byte[8 + studentData.length];
        System.arraycopy(requestId.getBytes(), 0, responseData, 0, 8);
        System.arraycopy(studentData, 0, responseData, 8, studentData.length);

        DatagramPacket responsePacket = new DatagramPacket(responseData, responseData.length, inetAddress, port);
        socket.send(responsePacket);

        // (d) Đóng socket
        socket.close();
    }

    private static String standardName(String name) {
        StringBuilder result = new StringBuilder();
        String[] words = name.split("\\s+");
        for (String word : words) {
            if (!word.isEmpty()) {
                result.append(Character.toUpperCase(word.charAt(0)));
                result.append(word.substring(1).toLowerCase());
                result.append(" ");
            }
        }
        return result.toString().trim();
    }

    private static String standardEmail(String name) {

        StringBuilder emailBuilder = new StringBuilder();
        String[] words = name.split("\\s+");

        String lastName = words[words.length - 1];
        emailBuilder.append(lastName.toLowerCase());

        for (int i = 0; i < words.length - 1; i++) {
            emailBuilder.append(Character.toLowerCase(words[i].charAt(0)));
        }

        emailBuilder.append("@ptit.edu.vn");

        return emailBuilder.toString();
    }
}