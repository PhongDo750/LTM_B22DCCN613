import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.net.SocketTimeoutException;

public class Main {
    public static void main(String[] args) {
        String localhost = "203.162.10.109";
        int port = 2206;
        String studentCode = "B22DCCN613";
        String qCode = "aTDRkCY8";

        try (Socket socket = new Socket()) {
            socket.connect(new InetSocketAddress(localhost, port), 5000);
            socket.setSoTimeout(5000);

            InputStream in = socket.getInputStream();
            OutputStream out = socket.getOutputStream();

            // (a) Gửi "studentCode;qCode"
            String request = studentCode + ";" + qCode + "\n";
            out.write(request.getBytes("UTF-8"));
            out.flush();
            System.out.println(">>> Sent: " + request.trim());

            // (b) Nhận chuỗi số từ server
            byte buffer[] = new byte[1024];
            int len = in.read(buffer);
            String numbersLine = new String(buffer, 0, len);
            System.out.println(">>> Received: " + numbersLine);

            // (c) Tính tổng
            int sum = 0;
            if (numbersLine != null && !numbersLine.isEmpty()) {
                String[] parts = numbersLine.split(",\\s*");
                for (String p : parts) {
                    if (isPrime(Integer.parseInt(p))) {
                        sum += Integer.parseInt(p.trim());
                    }
                }
            }

            // Gửi kết quả tổng lên server
            String result = sum + "\n";
            out.write(result.getBytes("UTF-8"));
            out.flush();
            System.out.println(">>> Sent sum: " + sum);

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

    private static boolean isPrime(int n) {
        if (n < 2) return false;
        for (int i = 2; i <= Math.sqrt(n); i++) {
            if (n % i == 0) {
                return false;
            }
        }
        return true;
    }
}