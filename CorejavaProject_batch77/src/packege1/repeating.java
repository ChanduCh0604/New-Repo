package packege1;

import java.util.HashMap;
import java.util.Map;

public class repeating {

    public static void main(String[] args) {
        HashMap<Character, Integer> hm = new HashMap<>();
        String s = "swiss";

        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);
            hm.put(ch, hm.getOrDefault(ch, 0) + 1);
        }
        

        for (Map.Entry<Character, Integer> entry : hm.entrySet()) {
        	
            System.out.println(entry.getKey() + " -> " + entry.getValue());
        }
    }
}
