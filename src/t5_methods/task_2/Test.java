package t5_methods.task_2;

import java.util.Arrays;

public class Test {
    public static void main(String[] args) {
// TODO: посчитать количество дней с комфортной температурой
//        countComfortDays(may2022); // Количество дней с комфортной температурой: 11

int[] may2022 = {26, 19, 13, 17, 20, 24, 12, 17, 21, 19, 20, 23, 26, 25, 24, 27, 26, 18, 20, 25, 31, 20, 22, 28, 30, 34, 31, 16, 27, 30, 24};
int[] may2023 ={12, 12, 15, 17, 22, 25, 27, 29, 21, 24, 27, 21, 25, 13, 20, 23, 24, 12, 19, 23, 24, 26, 24, 25, 27, 22, 23, 23, 29, 33, 33};
//        countComfortDays(may2023); // Количество дней с комфортной температурой: 7

countComfortDays(may2022, 10, 15); // Количество дней с комфортной температурой: 2
countComfortDays(may2022, 16, 16); // Количество дней с комфортной температурой: 1
countComfortDays(may2022, 15, 14); // Минимальная температура не может быть больше максимальной
    }

    private static void countComfortDays(int[] days, int minTemp, int maxTemp) {
        if (minTemp > maxTemp) {
            System.out.println("Минимальная температура не может быть больше максимальной");
        } else {
            long count = Arrays.stream(days)
                    .filter(temp -> temp >= minTemp && temp <= maxTemp)
                    .count();

            System.out.println("Количество дней с комфортной температурой: " + count);
        }
    }
}
