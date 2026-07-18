package t5_methods.example_6;

import java.util.Arrays;

public class Test {
    public static void main(String[] args) {
        int[] a = {1,2,3};
        test(a);
        System.out.println(Arrays.toString(a));

        // стек и куча
        // garbage collector
    }

    public static void test(int[] a) {
        System.out.println(Arrays.toString(a));
        a[0] = 999;
        System.out.println(Arrays.toString(a));
    }
}
