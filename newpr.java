import java.io.File;
import java.io.FileWriter;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Scanner;

// 1. Власне виключення для помилок меню (щоб не використовувати загальний Exception)
class MenuChoiceException extends Exception {
    public MenuChoiceException(String message) { super(message); }
}

public class Main {
    // Ім'я файлу, з яким буде працювати наш редактор
    static final String FILE_NAME = "text_editor_file.txt";

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Головний цикл програми
        while (true) {
            try {
                showMenu();
                String choice = scanner.nextLine().trim();

                if (choice.isEmpty()) {
                    throw new MenuChoiceException("Ви нічого не ввели. Оберіть пункт від 1 до 3.");
                }

                if (choice.equals("1")) {
                    writeToFile(scanner);
                } else if (choice.equals("2")) {
                    readFile();
                } else if (choice.equals("3")) {
                    System.out.println("Вихід з текстового редактора. До побачення!");
                    break; // Зупиняємо програму
                } else {
                    throw new MenuChoiceException("Невірна команда '" + choice + "'. Введіть 1, 2 або 3.");
                }

            } catch (MenuChoiceException e) {
                // Обробка помилки неправильного вводу в меню
                System.out.println("[ПОМИЛКА МЕНЮ]: " + e.getMessage());
            }

            System.out.println("----------------------------------------");
        }
    }

    // Функція відображення меню
    public static void showMenu() {
        System.out.println("\n=== ТЕКСТОВИЙ РЕДАКТОР ===");
        System.out.println("1 - Записати рядок до файлу");
        System.out.println("2 - Прочитати увесь вміст файлу");
        System.out.println("3 - Вийти з редактора");
        System.out.print("Оберіть опцію: ");
    }

    // Окрема функція для ЗАПИСУ до файлу
    public static void writeToFile(Scanner scanner) {
        System.out.print("Введіть рядок для запису у файл: ");
        String textLine = scanner.nextLine();

        // Конструкція try-with-resources автоматично закриє файл після запису
        // true означає, що текст буде додаватись в кінець файлу (append mode)
        try (FileWriter writer = new FileWriter(FILE_NAME, true)) {
            writer.write(textLine + "\n");
            System.out.println("[УСПІХ]: Рядок успішно записано до файлу!");
        } catch (IOException e) {
            // Обробляємо помилку запису (наприклад, файл заблоковано системою)
            System.out.println("[ПОМИЛКА ЗАПИСУ]: Не вдалося записати дані у файл. " + e.getMessage());
        }
    }

    // Окрема функція для ЧИТАННЯ всього файлу
    public static void readFile() {
        File file = new File(FILE_NAME);

        System.out.println("\n--- ВМІСТ ФАЙЛУ (" + FILE_NAME + ") ---");

        // Використовуємо Scanner для зчитування файлу з самого початку
        try (Scanner fileScanner = new Scanner(file)) {
            boolean hasContent = false;

            while (fileScanner.hasNextLine()) {
                String line = fileScanner.nextLine();
                System.out.println(line);
                hasContent = true;
            }

            if (!hasContent) {
                System.out.println("(Файл порожній)");
            }

        } catch (FileNotFoundException e) {
            // Обробляємо помилку, якщо файлу ще не існує (користувач нічого не записував)
            System.out.println("[ПОМИЛКА ЧИТАННЯ]: Файл ще не створено. Спочатку запишіть щось (Опція 1).");
        }
        System.out.println("---------------------------------------");
    }
}