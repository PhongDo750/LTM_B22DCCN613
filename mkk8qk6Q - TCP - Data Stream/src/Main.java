import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.net.SocketTimeoutException;
import java.util.Arrays;

public class Main {
    public static void main(String[] args) {
        String host = "203.162.10.109";  // hoặc IP server thật
        int port = 2207;
        String studentCode = "B22DCCN613";
        String qCode = "mkk8qk6Q";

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

            //(b) Nhận dữ liệu
            String str = in.readUTF();
            System.out.println(">>> Received: " + str);

            // Parse chuỗi -> mảng int
            String[] parts = str.split(",");
            int[] arr = new int[parts.length];
            for (int i = 0; i < parts.length; i++) {
                arr[i] = Integer.parseInt(parts[i].trim());
            }

            // (c) Tính số lần đổi chiều + tổng biến thiên
            int changes = 0;
            int variation = 0;
            Integer prevDir = null; // +1 tăng, -1 giảm

            for (int i = 1; i < arr.length; i++) {
                int diff = arr[i] - arr[i - 1];
                if (diff != 0) {
                    int dir = diff > 0 ? 1 : -1;
                    if (prevDir != null && dir != prevDir) {
                        changes++;
                    }
                    prevDir = dir;
                }
                variation += Math.abs(diff);
            }

            // (c) Gửi kết quả lên server
            out.writeInt(changes);
            out.writeInt(variation);
            out.flush();

            System.out.println(">>> Sent changes=" + changes + ", variation=" + variation);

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