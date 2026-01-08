package base;

import java.io.*;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.util.HashMap;
import java.util.Map;

public abstract class UDPBase {
    public DatagramSocket socket;
    public int port;
    public InetAddress address;

    public UDPBase(DatagramSocket socket, int port, InetAddress address) {
        this.socket = socket;
        this.port = port;
        this.address = address;
    }

    public String receiveString(String studentCode) throws IOException {
        socket.send(new DatagramPacket(studentCode.getBytes(), studentCode.length(), address, port));

        byte[] buffer = new byte[1024];
        DatagramPacket packet = new DatagramPacket(buffer, buffer.length);
        socket.receive(packet);
        return new String(packet.getData(), 0, packet.getLength());
    }

    public Map<String, Object> receiveObject(String studentCode) throws IOException, ClassNotFoundException {
        socket.send(new DatagramPacket(studentCode.getBytes(), studentCode.length(), address, port));

        byte[] buffer = new byte[1024];
        DatagramPacket packet = new DatagramPacket(buffer, buffer.length);
        socket.receive(packet);

        String requestId = new String(packet.getData(), 0, 8);

        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(packet.getData(), 8, packet.getLength() - 8);
        ObjectInputStream objectInputStream = new ObjectInputStream(byteArrayInputStream);
        Object object = objectInputStream.readObject();

        HashMap<String, Object> result = new HashMap<>();
        result.put(requestId, object);
        return result;
    }


    public void sendMessage(int flag, String requestId, Object object, String result) throws IOException {
        if (flag == 1) {
            socket.send(new DatagramPacket(result.getBytes(), result.length(), address, port));
        } else {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            ObjectOutputStream objectOutputStream = new ObjectOutputStream(byteArrayOutputStream);
            objectOutputStream.writeObject(object);
            objectOutputStream.flush();

            byte[] objectData = byteArrayOutputStream.toByteArray();
            byte[] responseData = new byte[objectData.length + 8];
            System.arraycopy(requestId.getBytes(), 0, responseData, 0, 8);
            System.arraycopy(objectData, 0, responseData, 8, objectData.length);
            socket.send(new DatagramPacket(responseData, responseData.length, address, port));
        }
    }

    public abstract void execute() throws IOException, ClassNotFoundException;
}
