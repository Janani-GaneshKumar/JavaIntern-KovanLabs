public class EscapeAnalysis {
    public static void main(String[] args) {
        for (int i = 0; i < 1000000; i++) {
            Object o = new Object(); // not escaping
        }
    }
}
