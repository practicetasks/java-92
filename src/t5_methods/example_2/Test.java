package t5_methods.example_2;

public class Test {
    public static void main(String[] args) {
        String[] firstWeek = {"Солнечно", "Облачно", "Солнечно", "Пасмурно", "Облачно", "Солнечно", "Облачно"};
        countSunnyDays(firstWeek);

        String[] secondWeek = {"Облачно", "Облачно", "Облачно", "Солнечно", "Облачно", "Облачно", "Облачно"};
        countSunnyDays(secondWeek);

        String[] thirdWeek = {"Солнечно", "Солнечно", "Солнечно", "Солнечно", "Солнечно", "Облачно", "Облачно"};
        countSunnyDays(thirdWeek);

        String[] firstTeamDevelopers = {"Frontend", "Backend", "DevOps", "Mobile", "Backend", "Backend"};
        String[] secondTeamDevelopers = {"DevOps", "DevOps", "DevOps", "Backend", "Backend"};
//        countDevelopers(firstTeamDevelopers, "Mobile");  // Количество Mobile разработчиков: 1
//        countDevelopers(secondTeamDevelopers, "DevOps"); // Количество DevOps разработчиков: 3
    }

    public static void countSunnyDays(String[] week) {
        int countSunnyDays = 0;
        for (int i = 0; i < week.length; i++) {
            if (week[i].equals("Солнечно")) {
                countSunnyDays++;
            }
        }
        System.out.println("Количество солнечных дней: " + countSunnyDays);
    }
}
