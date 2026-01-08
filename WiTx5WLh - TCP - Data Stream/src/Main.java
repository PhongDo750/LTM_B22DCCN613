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
        String qCode = "WiTx5WLh";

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
            int k = in.readInt();
            String str = in.readUTF();
            System.out.println(">>> Received: " + "k: " + k + "str :" + str);

            //(c) Xử lý dữ liệu
            String result = reverseByK(str, k);
            out.writeUTF(result);
            out.flush();
            System.out.println(">>> Reversed: " + result);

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

    private static String reverseByK(String str, int k) {
        String[] parts = str.split(",\\s*");
        for (int i = 0; i < parts.length; i += k) {
            int left = i;
            int right = Math.min(i + k - 1, parts.length - 1); // tránh vượt quá mảng
            while (left < right) {
                // đảo ngược tại chỗ
                String tmp = parts[left];
                parts[left] = parts[right];
                parts[right] = tmp;
                left++;
                right--;
            }
        }
        return String.join(",", parts);
    }
}