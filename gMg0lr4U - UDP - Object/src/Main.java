import UDP.Employee;

import java.io.*;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;

public class Main {
    public static void main(String[] args) throws IOException, ClassNotFoundException {
        DatagramSocket socket = new DatagramSocket();
        InetAddress inetAddress = InetAddress.getByName("203.162.10.109");
        int port = 2209;

        //(a)
        String data = ";B22DCCN613;gMg0lr4U";
        DatagramPacket datagramPacket = new DatagramPacket(data.getBytes(), data.length(), inetAddress, port);
        socket.send(datagramPacket);

        //(b)
        byte[] buffer = new byte[1024];
        DatagramPacket receivePacket = new DatagramPacket(buffer, buffer.length);
        socket.receive(receivePacket);

        String requestId = new String(receivePacket.getData(), 0, 8);
        System.out.println("requestId: " + requestId);
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(buffer, 8, buffer.length - 8);
        ObjectInputStream objectInputStream = new ObjectInputStream(byteArrayInputStream);
        Employee employee = (Employee) objectInputStream.readObject();
        System.out.println("Employee: " + employee);

        employee.setSalary(calculateSalary(employee.getHireDate(), employee.getSalary()));
        employee.setHireDate(standardDayOfBirth(employee.getHireDate()));
        employee.setName(standardName(employee.getName()));

        System.out.println("Employee: " + employee);

        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        ObjectOutputStream objectOutputStream = new ObjectOutputStream(byteArrayOutputStream);
        objectOutputStream.writeObject(employee);
        objectOutputStream.flush();

        byte[] employeeData = byteArrayOutputStream.toByteArray();
        byte[] responseData = new byte[8+employeeData.length];
        System.arraycopy(requestId.getBytes(), 0, responseData, 0, 8);
        System.arraycopy(employeeData, 0, responseData, 8, employeeData.length);

        DatagramPacket responsePacket = new DatagramPacket(responseData, responseData.length, inetAddress, port);
        socket.send(responsePacket);

        socket.close();

    }

    private static String standardName(String name) {
        String[] words = name.split(" ");
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < words.length; i++) {
            sb.append(Character.toUpperCase(words[i].charAt(0)));
            sb.append(words[i].substring(1).toLowerCase());
            sb.append(" ");
        }
        return sb.toString().trim();
    }

    private static String standardDayOfBirth(String hireDate) {
        String[] words = hireDate.split("-");
        StringBuilder sb = new StringBuilder();
        sb.append(words[2]).append("/").append(words[1]).append("/").append(words[0]);
        return sb.toString().trim();
    }

    private static double calculateSalary(String hireDate, double salary) {
        String[] words = hireDate.split("-");
        int year = Integer.parseInt(words[0]);
        double percentIncrease = 0.0;
        while (year > 0) {
            percentIncrease += year % 10;
            year /= 10;
        }
        return salary + (percentIncrease / 100.0) * salary;
    }
}