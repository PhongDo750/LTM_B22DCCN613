import java.io.*;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.net.SocketTimeoutException;
import java.util.Arrays;

public class Main {
    public static void main(String[] args) {
        String host = "203.162.10.109";
        int port = 2206;
        String studentCode = "B22DCCN613";
        String qCode = "uqYWSNaK";

        try (Socket socket = new Socket()) {
            // (1) Kết nối tới server với timeout 5s
            socket.connect(new InetSocketAddress(host, port), 5000);
            socket.setSoTimeout(5000);

            InputStream in = socket.getInputStream();
            OutputStream out = socket.getOutputStream();

            // (a) Gửi "studentCode;qCode"
            String request = studentCode + ";" + qCode;
            out.write(request.getBytes());
            out.flush();
            System.out.println(">>> Sent: " + request);

            // (b) Nhận chuỗi số từ server
            byte buffer[] = new byte[1024];
            int len = in.read(buffer);
            String numbersStr = new String(buffer, 0, len);
            System.out.println(">>> Received: " + numbersStr);

            // Parse thành mảng số nguyên
            int[] numbers = Arrays.stream(numbersStr.split(","))
                    .map(String::trim)
                    .mapToInt(Integer::parseInt)
                    .toArray();

            // (c) Tìm cặp số gần nhất với 2 * average
            String answer = findClosestPair(numbers);
            out.write(answer.getBytes());
            out.flush();
            System.out.println(">>> Sent answer: " + answer);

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

    // Hàm tìm cặp gần nhất với 2 * average
    private static String findClosestPair(int[] arr) {
        double avg = Arrays.stream(arr).average().orElse(0);
        double target = 2 * avg;

        int n = arr.length;
        int num1 = arr[0], num2 = arr[1];
        double minDiff = Math.abs(arr[0] + arr[1] - target);

        for (int i = 0; i < n; i++) {
            for (int j = i + 1; j < n; j++) {
                int sum = arr[i] + arr[j];
                double diff = Math.abs(sum - target);
                if (diff < minDiff) {
                    minDiff = diff;
                    num1 = Math.min(arr[i], arr[j]);
                    num2 = Math.max(arr[i], arr[j]);
                }
            }
        }
        return num1 + "," + num2;
    }
}