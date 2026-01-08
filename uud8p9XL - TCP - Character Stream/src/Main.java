import java.io.*;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.net.SocketTimeoutException;
import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        String localhost = "203.162.10.109";
        int port = 2208;
        String studentCode = "B22DCCN613";
        String qCode = "uud8p9XL";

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
            String domainsLine = reader.readLine();
            System.out.println(">>> Received domains: " + domainsLine);

            //(c) Lọc các domain .edu
            List<String> eduDomains = new ArrayList<>();
            if (domainsLine != null) {
                String[] domains = domainsLine.split(",\\s*");
                for (String domain : domains) {
                    if (domain.trim().toLowerCase().endsWith(".edu")) {
                        eduDomains.add(domain.trim());
                    }
                }
            }

            String eduResult = String.join(", ", eduDomains);
            writer.write(eduResult);
            writer.newLine();
            writer.flush();
            System.out.println("response: " + eduResult);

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
}