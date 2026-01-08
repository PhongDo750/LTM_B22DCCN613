package TH3;

import base.UDPBase;

import java.io.IOException;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.util.Arrays;

public class TH3 extends UDPBase {
    public TH3(DatagramSocket socket, int port, InetAddress address) {
        super(socket, port, address);
    }

    @Override
    public void execute() throws IOException, ClassNotFoundException {
        String receivePacket = receiveString(";B22DCCN613;z8qKwv91");

        String[] split = receivePacket.split(";");
        String[] words = split[1].split(" ");
        String[] sortedWords = Arrays.stream(words)
                .sorted(String.CASE_INSENSITIVE_ORDER.reversed())
                .toArray(String[]::new);
        String result = split[0] + ";" + String.join(",", sortedWords);
        sendMessage(1, null, null, result);
    }
}
