import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import java.util.concurrent.TimeUnit;

public class Main {
    public static void main(String[] args) throws IOException, InterruptedException {
        Scanner sc = new Scanner(System.in);

        List<Process> processes = new ArrayList<>();
        List<Long> pids = new ArrayList<>();

        // запуск трех процессов
        for (int i = 0; i < 3; i++) {
            System.out.println("Введите название приложения №" + (i + 1) + ":");
            String appName = sc.nextLine().trim();

            Process process = new ProcessBuilder(appName).start();

            processes.add(process);
            pids.add(process.pid());

            System.out.println("Процесс запущен. PID: " + process.pid());
        }

        // вывод информации о процессах
        System.out.println("\nИнформация о запущенных процессах:");

        for (int i = 0; i < processes.size(); i++) {
            Process process = processes.get(i);

            System.out.println("Процесс №" + (i + 1));
            System.out.println("PID: " + pids.get(i));
            System.out.println("Состояние: " +
                    (process.isAlive() ? "работает" : "завершен"));

            if (!process.isAlive()) {
                System.out.println("Код завершения: " + process.exitValue());
            }

        }

        // завершение процессов
        for (int i = 0; i < processes.size(); i++) {
            Process process = processes.get(i);

            if (!process.isAlive()) {
                System.out.println("Процесс №" + (i + 1) + " уже завершен.");
                continue;
            }

            System.out.println("Завершить процесс №" + (i + 1) + "? (да/нет)");
            String answer = sc.nextLine();

            if (answer.equalsIgnoreCase("да")) {
                process.destroy();

                boolean finished = process.waitFor(5, TimeUnit.SECONDS);

                if (finished) {
                    System.out.println("Процесс успешно завершен.");
                } else {
                    System.out.println("Процесс еще работает.");
                }
            } else {
                System.out.println("Процесс оставлен работать.");
            }
        }

        sc.close();
    }
}