public class LoaderDemo {
    public static void main(String[] args) {
        System.out.println(LoaderDemo.class.getClassLoader());
        System.out.println(String.class.getClassLoader()); // null = bootstrap
    }
}
