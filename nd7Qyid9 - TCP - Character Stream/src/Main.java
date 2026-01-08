import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.net.Socket;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

public class Main {
    public static void main(String[] args) throws Exception {
        Socket socket = new Socket("203.162.10.109", 2208);
        BufferedWriter out = new BufferedWriter(new OutputStreamWriter(socket.getOutputStream()));
        BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()));

        String studentCode = "B22DCCN613;nd7Qyid9";
        out.write(studentCode + "\n");
        out.flush();

        String receive = in.readLine();
        String[] words = receive.split(" ");
        Map<Character, Integer> map = new HashMap<>();
        for (String word : words) {
            for (char ch : word.toCharArray()) {
                map.put(ch, map.getOrDefault(ch, 0) + 1);
            }
        }

        StringBuilder sb = new StringBuilder();
        for (String word : words) {
            for (char ch : word.toCharArray()) {
                if (map.containsKey(ch) && map.get(ch) > 1) {
                    sb.append(ch + ":" + map.get(ch) + ",");
                    map.remove(ch);
                }
            }
        }

        System.out.println(sb);
        out.write(sb.toString());
        out.flush();

        in.close();
        out.close();
        socket.close();

    }
}