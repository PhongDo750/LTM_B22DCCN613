import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.net.SocketTimeoutException;

public class Main {
    public static void main(String[] args) {
        String host = "203.162.10.109";
        int port = 2207;
        String studentCode = "B22DCCN613";
        String qCode = "DwOtPQ3z";

        try (Socket socket = new Socket()) {
            // (1) Kết nối TCP với timeout 5s
            socket.connect(new InetSocketAddress(host, port), 5000);
            socket.setSoTimeout(5000);

            // (2) Tạo luồng dữ liệu nhị phân
            DataInputStream in = new DataInputStream(socket.getInputStream());
            DataOutputStream out = new DataOutputStream(socket.getOutputStream());

            // (a) Gửi "studentCode;qCode"
            String request = studentCode + ";" + qCode;
            out.writeUTF(request);
            out.flush();
            System.out.println(">>> Sent: " + request);

            // (b) Nhận 1 số nguyên a
            int a = in.readInt();
            System.out.println(">>> Received a=" + a);

            // (c) Chuyển đổi
            String octal = Integer.toOctalString(a);
            String hex = Integer.toHexString(a).toUpperCase();

            out.writeUTF(octal + ";" + hex);
            out.flush();
            System.out.println("octal : " + octal + ", hex : " + hex);

            // (d) Đóng kết nối
            in.close();
            out.close();
            socket.close();
            System.out.println(">>> Connection closed.");

        } catch (SocketTimeoutException e) {
            System.out.println(">>> Socket timed out.");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}