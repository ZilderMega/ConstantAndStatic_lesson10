import java.util.Scanner;

public class Task2 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        final String EVEN_NAME = scanner.nextLine();
        final String ODD_NAME = scanner.nextLine();
        Counter evenCounter = new Counter(EVEN_NAME);
        Counter oddCounter = new Counter(ODD_NAME);

        for (int i = 1; i <= 100; i++) {
            if (i % 2 == 0) {
                evenCounter.increment();
            } else {
                oddCounter.increment();
            }
        }

        printCounterValue(evenCounter);
        printCounterValue(oddCounter);
    }

    static void printCounterValue(Counter counter) {
        System.out.printf("%s: %d\n", counter.name, counter.counter);
    }
}
