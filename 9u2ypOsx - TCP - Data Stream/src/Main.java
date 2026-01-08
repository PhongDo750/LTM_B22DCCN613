import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.net.SocketTimeoutException;

public class Main {
    public static void main(String[] args) {
        String host = "203.162.10.109";  // hoặc IP server thật
        int port = 2207;
        String studentCode = "B22DCCN613";
        String qCode = "9u2ypOsx";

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

            // (b) Nhận 2 số nguyên a, b từ server
            int a = in.readInt();
            int b = in.readInt();
            System.out.println(">>> Received a=" + a + ", b=" + b);

            // (c) Tính tổng và tích, gửi lần lượt
            int sum = a + b;
            int multiply = a * b;

            out.writeInt(sum);
            out.writeInt(multiply);
            out.flush();
            System.out.println("sum : " + sum + ", multiply : " + multiply);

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