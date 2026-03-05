public class StringConcat {
    public static void main(String[] args) {
        String s = "";
        for (int i = 0; i < 100000; i++) {
            s += i; // inefficient
        }
    }
}
