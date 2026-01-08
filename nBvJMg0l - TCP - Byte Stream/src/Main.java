import java.io.InputStream;
import java.io.OutputStream;
import java.net.Socket;
import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) throws Exception {
        Socket socket = new Socket("203.162.10.109", 2206);
        InputStream in = socket.getInputStream();
        OutputStream out = socket.getOutputStream();

        String studentCode = "B22DCCN613;nBvJMg0l";
        out.write(studentCode.getBytes());
        out.flush();

        byte[] buffer = new byte[1024];
        int len = in.read(buffer);
        String result = new String(buffer, 0, len);
        System.out.println(result);
        List<String> nums = new ArrayList<>();
        nums.add(result);
        int cur = Integer.parseInt(result);
        while(cur != 1) {
            if (cur % 2 == 0) {
                int next = cur / 2;
                nums.add(String.valueOf(next));
                cur = next;
            } else {
                int next = 3 * cur + 1;
                nums.add(String.valueOf(next));
                cur = next;
            }
        }

        int lenNums = nums.size();
        String numString = String.join(" ", nums);
        String results = numString + "; " + lenNums;
        System.out.println(results);

        out.write(results.getBytes());
        out.flush();

        out.close();
        in.close();
        socket.close();
    }
}