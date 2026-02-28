import java.util.LinkedHashMap;
import java.util.Map;

public class CharacterCount {
    public static void main(String[] args) {
        String input = "hello world";

        Map<Character, Integer> map = new LinkedHashMap<>();

        for (char ch : input.toCharArray()) {
            if (ch == ' ') continue;
            map.put(ch, map.getOrDefault(ch, 0) + 1);
        }

        StringBuilder result = new StringBuilder();
        for (Map.Entry<Character, Integer> entry : map.entrySet()) {
            result.append(entry.getKey()).append(":").append(entry.getValue()).append(", ");
        }

        if (result.length() > 0) result.setLength(result.length() - 2);

        System.out.println(result);
    }
}