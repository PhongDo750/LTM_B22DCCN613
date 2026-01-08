import TH1.TH1;
import TH2.TH2;
import TH3.TH3;

import java.net.DatagramSocket;
import java.net.InetAddress;

public class Main {
    public static void main(String[] args) throws Exception {
        DatagramSocket socket = new DatagramSocket();
        InetAddress address = InetAddress.getByName("203.162.10.109");

//         TH1 th1 = new TH1(socket, 2209, address);
//         th1.execute();

//        TH2 th2 = new TH2(socket, 2209, address);
//        th2.execute();

         TH3 th3 = new TH3(socket, 2208, address);
         th3.execute();
    }
}