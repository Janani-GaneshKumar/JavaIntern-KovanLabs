import java.util.ArrayList;
import java.util.List;

public class HeapOverflow {
    public static void main(String[] args) {
        List<Object> list = new ArrayList<>();
        while (true) {
            list.add(new Object());
        }
    }
}

//Observation
/*
Heap is a  part of jvm which stores object
By default JVM sets the maximum heap size but can override it using -Xmx

java -Xmx32m HeapOverflow limits heap size to 32mb
 */