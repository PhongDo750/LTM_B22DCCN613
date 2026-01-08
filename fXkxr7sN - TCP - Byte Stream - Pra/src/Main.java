import java.io.InputStream;
import java.io.OutputStream;
import java.net.Socket;
import java.util.Arrays;

public class Main {
    public static void main(String[] args) throws Exception {
        Socket socket = new Socket("203.162.10.109", 2206);
        InputStream in = socket.getInputStream();
        OutputStream out = socket.getOutputStream();

        String studentCode = "B22DCCN613;fXkxr7sN";
        out.write(studentCode.getBytes());
        out.flush();

        byte[] buffer = new byte[1024];
        int len = in.read(buffer);
        String result = new String(buffer, 0, len);
        System.out.println(result);
        String[] nums = result.split("\\|");
        int sum = Arrays.stream(nums).mapToInt(Integer::parseInt).sum();

        out.write(String.valueOf(sum).getBytes());
        out.flush();

        out.close();
        in.close();
        socket.close();
    }
}