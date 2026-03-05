public class HotLoop {
    public static void main(String[] args) {
        for (int i = 0; i < 10000000; i++) {
            Math.sqrt(i);
        }
    }
}
