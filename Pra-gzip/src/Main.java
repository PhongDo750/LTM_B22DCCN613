import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.Socket;
import java.util.Arrays;
import java.util.zip.GZIPInputStream;
import java.util.zip.GZIPOutputStream;

public class Main {
    public static void main(String[] args) throws Exception {
        Socket socket = new Socket("127.0.0.1", 8080);
        InputStream in = socket.getInputStream();
        OutputStream out = socket.getOutputStream();

        String studentCode = "B22DCCN613;fXkxr7sN";
        out.write(studentCode.getBytes());
        out.flush();

        GZIPInputStream gzip = new GZIPInputStream(in);
        ByteArrayOutputStream baos = new ByteArrayOutputStream();

        byte[] buffer = new byte[1024];
        int length;

        while ((length = gzip.read(buffer)) != -1) {
            baos.write(buffer, 0, length);
        }

        String result = new String(baos.toByteArray());
        String[] nums = result.split("\\|");

        int sum = Arrays.stream(nums).mapToInt(Integer::parseInt).sum();

        GZIPOutputStream gzipOut = new GZIPOutputStream(out);
        gzipOut.write(String.valueOf(sum).getBytes());
        gzipOut.flush();

        gzipOut.finish();
        gzipOut.close();
        socket.close();
    }
}