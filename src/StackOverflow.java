public class StackOverflow {
    public static void recurse() {
        recurse(); // no base condition
    }
    public static void main(String[] args) {
        recurse();
    }
}
