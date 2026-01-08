package TH2;

import UDP.Employee;
import base.UDPBase;

import java.io.IOException;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.util.HashMap;

public class TH2 extends UDPBase {
    public TH2(DatagramSocket socket, int port, InetAddress address) {
        super(socket, port, address);
    }

    @Override
    public void execute() throws IOException, ClassNotFoundException {
        HashMap<String, Object> map = (HashMap<String, Object>) receiveObject(";B22DCCN613;gMg0lr4U");
        String requestId = map.keySet().iterator().next();
        Employee employee = (Employee) map.get(requestId);

        employee.setName(normalizeName(employee.getName()));
        employee.setSalary(normalizeSalary(employee.getSalary(), employee.getHireDate()));
        employee.setHireDate(normalizeYear(employee.getHireDate()));

        sendMessage(0, requestId, employee, null);
    }

    private String normalizeName(String name) {
        StringBuilder sb = new StringBuilder();
        String[] words = name.split(" ");
        for (String word : words) {
            sb.append(word.substring(0, 1).toUpperCase());
            sb.append(word.substring(1).toLowerCase() + " ");
        }
        return sb.toString().trim();
    }

    private double normalizeSalary(double salary, String hireDate) {
        String[] words = hireDate.split("-");
        int year = Integer.parseInt(words[0]);
        int sum = 0;
        while (year > 0) {
            sum += year % 10;
            year /= 10;
        }
        return salary + (sum/100.0) * salary;
    }

    private String normalizeYear(String hireDate) {
        String[] words = hireDate.split("-");
        return words[2] + "/" + words[1] + "/" + words[0];
    }
}
