import java.util.HashMap;
import java.util.Map;

public class MemoryLeak {
    static Map<Integer, String> map = new HashMap<>();
    public static void main(String[] args) {
        int i = 0;
        while (true) {
            map.put(i++, "Leak" + i); // never removed
        }
    }
}
