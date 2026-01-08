import java.io.InputStream;
import java.io.OutputStream;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.zip.GZIPInputStream;
import java.util.zip.GZIPOutputStream;

public class Server {

    public static void main(String[] args) throws Exception {
        ServerSocket serverSocket = new ServerSocket(8080);
        System.out.println("Server đang chạy ở port 8080...");

        Socket socket = serverSocket.accept();
        System.out.println("Client đã kết nối!");

        InputStream in = socket.getInputStream();
        OutputStream out = socket.getOutputStream();

        // 1️⃣ Nhận studentCode;qCode
        byte[] buffer = new byte[1024];
        int len = in.read(buffer);
        String info = new String(buffer, 0, len);
        System.out.println("Nhận từ client: " + info);

        // 2️⃣ Gửi dữ liệu cho client (chuỗi số, GZIP)
        String data = "10|20|30|40|50"; // tổng = 150
        GZIPOutputStream gzipOut = new GZIPOutputStream(out);
        gzipOut.write(data.getBytes());
        gzipOut.finish();
        gzipOut.flush();

        // 3️⃣ Nhận kết quả từ client (GZIP)
        GZIPInputStream gzipIn = new GZIPInputStream(in);
        byte[] resultBuf = new byte[1024];
        int resultLen = gzipIn.read(resultBuf);
        String result = new String(resultBuf, 0, resultLen);

        System.out.println("Tổng client gửi về: " + result);

        socket.close();
        serverSocket.close();
        System.out.println("Server kết thúc.");
    }
}
