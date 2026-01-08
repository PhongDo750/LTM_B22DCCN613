import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.net.Socket;

public class Main {
    public static void main(String[] args) throws Exception {
        Socket socket = new Socket("203.162.10.109", 2207);
        DataInputStream in  = new DataInputStream(socket.getInputStream());
        DataOutputStream out = new DataOutputStream(socket.getOutputStream());

        String studentCode = "B22DCCN613;4TdwQRWl";
        out.writeUTF(studentCode);
        out.flush();

        String code = in.readUTF();
        int s = in.readInt();
        System.out.println(code);
        System.out.println(s);

        String result = decryptCaesar(code, s);
        System.out.println(result);
        out.writeUTF(result);

        out.flush();
        out.close();
        in.close();
        socket.close();
    }

    public static String decryptCaesar(String text, int s) {
        StringBuilder sb = new StringBuilder();

        for (char ch : text.toCharArray()) {
            if (ch >= 'a' && ch <= 'z') {
                sb.append((char) ((ch - 'a' - s + 26) % 26 + 'a'));
            } else if (ch >= 'A' && ch <= 'Z') {
                sb.append((char) ((ch - 'A' - s + 26) % 26 + 'A'));
            } else {
                sb.append(ch);
            }
        }
        return sb.toString();
    }
}