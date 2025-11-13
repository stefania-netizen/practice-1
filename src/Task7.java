public class Task7 {

    // Метод для вычисления факториала
    public static long factorial(int n) {
        if (n < 0) {
            throw new IllegalArgumentException("Факториал определен только для неотрицательных чисел");
        }

        long result = 1;
        for (int i = 1; i <= n; i++) {
            result *= i;
        }
        return result;
    }

    public static void main(String[] args) {
        // Проверка работы метода
        System.out.println("Факториалы чисел от 0 до 10:");

        for (int i = 0; i <= 10; i++) {
            long fact = factorial(i);
            System.out.println(i + "! = " + fact);
        }

        // Дополнительная проверка
        System.out.println("\nДополнительные проверки:");
        System.out.println("5! = " + factorial(5));
        System.out.println("7! = " + factorial(7));
    }
}