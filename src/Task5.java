public class Task5 {
    public static void main(String[] args) {
        System.out.println("Аргументы командной строки:");

        for (int i = 0; i < args.length; i++) {
            System.out.println("Аргумент " + i + ": " + args[i]);
        }

        // Альтернативный вариант с foreach
        System.out.println("\nАльтернативный вывод:");
        for (String arg : args) {
            System.out.println(arg);
        }
    }
}