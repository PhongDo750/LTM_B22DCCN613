import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.net.Socket;

public class Main {
    public static void main(String[] args) throws Exception {
        Socket socket = new Socket("203.162.10.109", 2207);
        DataInputStream in = new DataInputStream(socket.getInputStream());
        DataOutputStream out = new DataOutputStream(socket.getOutputStream());

        String studentCode = "B22DCCN613;lJLPtSsa";
        out.writeUTF(studentCode);
        out.flush();

        int a = in.readInt();
        String result = Integer.toBinaryString(a);

        out.writeUTF(result);
        out.flush();

        in.close();
        out.close();
        socket.close();
    }
}