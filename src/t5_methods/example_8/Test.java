package t5_methods.example_8;

public class Test {
    public static void main(String[] args) {
        double[] expenses = {0, 0, 0};
        int value = 3;

        map(value, expenses);

        System.out.println(value);
        System.out.println(expenses[0] + " " + expenses[1] + " " +expenses[2]);
    }

    public static void map(int x, double[] expenses) {
        x = 4;
        expenses[0] = 999;
    }
}
