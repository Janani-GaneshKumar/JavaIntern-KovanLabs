public class NativeDemo {
    static {
        System.loadLibrary("nativeLib");
    }
    public native void nativeMethod();

    public static void main(String[] args) {
        new NativeDemo().nativeMethod();
    }
}
