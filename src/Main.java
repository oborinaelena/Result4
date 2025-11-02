import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String riddle = "Сидит дед, во сто шуб одет, кто его раздевает, тот слезы проливает.";
        String correctAnswer = "Заархивированный вирус";
        String hint = "Это связано с защитой компьютера";
        int attempts = 3;
        boolean hintUsed = false;

        System.out.println("Загадка: " + riddle);

        int attempt = 1;
        while (attempt <= attempts) {
            System.out.print("Попытка " + attempt + ": ");
            String userAnswer = scanner.nextLine();

            if (userAnswer.equalsIgnoreCase("Подсказка")) {
                if (attempt == 1 && !hintUsed) {
                    System.out.println("Подсказка: " + hint);
                    hintUsed = true;
                    // Даем еще одну попытку после подсказки
                    continue;
                } else {
                    System.out.println("Подсказка уже недоступна");
                    // Подсказка не доступна, повторно запросим ввод в той же попытке
                    continue;
                }
            }

            if (userAnswer.equalsIgnoreCase(correctAnswer)) {
                System.out.println("Правильно!");
                return;
            } else {
                if (hintUsed) {
                    System.out.println("Обидно, приходи в другой раз");
                    return;
                } else {
                    if (attempt < attempts) {
                        System.out.println("Подумай еще!");
                    } else {
                        System.out.println("Обидно, приходи в другой раз");
                    }
                }
            }

            attempt++;
        }
    }
}