import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.net.Socket;
import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) throws Exception {
        Socket socket = new Socket("203.162.10.109", 2208);
        BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
        BufferedWriter out = new BufferedWriter(new OutputStreamWriter(socket.getOutputStream()));

        String studentCode = "B22DCCN613;GMqXFoHI";
        out.write(studentCode + "\n");
        out.flush();

        String stringWord = in.readLine();
        String[] words = stringWord.split(",");
        List<String> stringBuilder = new ArrayList<>();
        for (String word : words) {
            if (word.endsWith(".edu")) {
                stringBuilder.add(word);
            }
        }
        String result = String.join(",", stringBuilder);
        System.out.println(result);
        out.write(result);
        out.flush();

        in.close();
        out.close();
        socket.close();
    }
}