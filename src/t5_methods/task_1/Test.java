package t5_methods.task_1;

public class Test {
    public static void main(String[] args) {
        showDate(2025, 12, 15); // Дата: 2025.12.15
        showDate(2025, 2, 15);  // Дата: 2025.02.15
        showDate(2025, 12, 5);  // Дата: 2025.12.05
        showDate(2025, 2, 5);   // Дата: 2025.02.05
    }

    public static void showDate(int year, int month, int day) {
        System.out.printf("Дата: %d.%02d.%02d\n", year, month, day);
    }
}
