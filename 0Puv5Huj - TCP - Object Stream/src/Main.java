import TCP.Product;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.net.SocketTimeoutException;

public class Main {
    public static void main(String[] args) {
        String localhost = "203.162.10.109";
        int port = 2209;
        String studentCode = "B22DCCN613";
        String qCode = "0Puv5Huj";

        try (Socket socket = new Socket()) {
            // (1) Kết nối TCP với timeout 5s
            socket.connect(new InetSocketAddress(localhost, port), 5000);
            socket.setSoTimeout(5000);

            // (2) Tạo luồng đối tượng
            ObjectOutputStream out = new ObjectOutputStream(socket.getOutputStream());
            ObjectInputStream in = new ObjectInputStream(socket.getInputStream());

            // (a) Gửi "studentCode;qCode"
            String request = studentCode + ";" + qCode;
            out.writeObject(request);
            out.flush();
            System.out.println(">>> Sent: " + request);

            // (b) Nhận đối tượng TCP.Product từ server
            Object obj = in.readObject();
            if (obj instanceof Product) {
                Product product = (Product) obj;

                // (c) Tính discount = tổng chữ số phần nguyên của price
                int discount = calcDiscount(product.getPrice());
                product.setDiscount(discount);

                // Gửi lại TCP.Product lên server
                out.writeObject(product);
                out.flush();
                System.out.println(">>> Sent updated product: " + product);
            }

            // (d) Đóng kết nối
            in.close();
            out.close();
            socket.close();
            System.out.println(">>> Connection closed.");

        } catch (SocketTimeoutException e) {
            System.out.println(">>> Socket timed out.");
        } catch (IOException e) {
            e.printStackTrace();
        } catch (ClassNotFoundException e) {
            throw new RuntimeException(e);
        }
    }

    // Hàm tính tổng chữ số trong phần nguyên của price
    private static int calcDiscount(double price) {
        int sum = 0;
        long integerPart = (long) price; // lấy phần nguyên
        while (integerPart > 0) {
            sum += integerPart % 10;
            integerPart /= 10;
        }
        return sum;
    }
}