import java.io.*;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.net.SocketTimeoutException;
import java.util.*;

public class Main {
    public static void main(String[] args) {
        String localhost = "203.162.10.109";
        int port = 2208;
        String studentCode = "B22DCCN613";
        String qCode = "a5cjpXm6";

        try (Socket socket = new Socket()){
            socket.connect(new InetSocketAddress(localhost, port), 5000);

            socket.setSoTimeout(5000);

            BufferedWriter writer = new BufferedWriter(new OutputStreamWriter(socket.getOutputStream(), "UTF-8"));
            BufferedReader reader = new BufferedReader(new InputStreamReader(socket.getInputStream(), "UTF-8"));

            //(a) Gửi "studentCode;qCode";
            String request = studentCode + ";" + qCode;
            writer.write(request);
            writer.newLine();
            writer.flush();
            System.out.println("request: " + request);

            //(b) Nhận  danh sách tên miền server
            String sentences = reader.readLine();
            System.out.println(">>> Received domains: " + sentences);

            //(c) Lọc các domain .edu
            String result = "";
            if (sentences != null) {
                String[] words = sentences.split(" ");
                result = handleReverseAndRLE(words);
            }


            writer.write(result);
            writer.newLine();
            writer.flush();
            System.out.println("response: " + result);

            //(d) Đóng kết nối
            reader.close();
            writer.close();
            socket.close();
            System.out.println(">>> Connection closed.");
        } catch (SocketTimeoutException e) {
            System.out.println("Socket timed out");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private static String handleReverseAndRLE(String[] words) {
        StringBuilder result = new StringBuilder();

        for (String word : words) {
            // 1. Đảo ngược từ
            String reversed = new StringBuilder(word).reverse().toString();

            // 2. Thực hiện RLE
            StringBuilder rle = new StringBuilder();
            int count = 1;
            for (int i = 1; i <= reversed.length(); i++) {
                if (i < reversed.length() && reversed.charAt(i) == reversed.charAt(i - 1)) {
                    count++;
                } else {
                    rle.append(reversed.charAt(i - 1));
                    if (count > 1) {
                        rle.append(count);
                    }
                    count = 1;
                }
            }

            result.append(rle).append(" ");
        }

        return result.toString().trim();
    }

}