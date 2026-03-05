public class Generations {
    public static void main(String[] args) {
        // Short-lived objects
        for (int i = 0; i < 100000; i++) {
            String temp = new String("temp" + i);
        }

        // Long-lived objects
        String[] cache = new String[10000];
        for (int i = 0; i < cache.length; i++) {
            cache[i] = "cached" + i;
        }
    }
}
