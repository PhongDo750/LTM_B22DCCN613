import RMI.CharacterService;

import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;
import java.util.HashMap;
import java.util.Map;

public class Main {
    public static void main(String[] args) throws Exception {
        Registry registry = LocateRegistry.getRegistry("203.162.10.109", 1099);
        CharacterService characterService = (CharacterService) registry.lookup("RMICharacterService");
        String studentCode = "B22DCCN613";
        String qCode = "HT3Z2ErG";
        String dataReceive = characterService.requestCharacter(studentCode, qCode);
        String[] words = dataReceive.split(" ");
        Map<Character, Integer> map = new HashMap<>();
        for (String word : words) {
            for (char c : word.toCharArray()) {
                map.put(c, map.getOrDefault(c, 0) + 1);
            }
        }


        int count = 0;
        StringBuilder stringBuilder = new StringBuilder();
        for (char c : dataReceive.toCharArray()) {
            if (map.containsKey(c)) {
                String key = String.valueOf(c);
                stringBuilder.append(key + map.get(c));
                map.remove(c);
            }

            if (c == ' ' && count != 1) {
                stringBuilder.append(" " + (words.length - 1));
                count = 1;
            }
        }

        System.out.println(stringBuilder.toString());
        characterService.submitCharacter(studentCode, qCode, stringBuilder.toString());
    }
}