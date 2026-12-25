public class Main {
    public static void main(String[] args) {
        int[] stats = {7, -2, 9, 0};
        int min = findMin(stats);
        System.out.println("Минимальное значение: " + min);
    }

    public static int findMin(int[] numbers) {
        // Если массив пустой, выбрасываем исключение для безопасности
        if (numbers == null || numbers.length == 0) {
            throw new IllegalArgumentException("Массив не должен быть пустым");
        }

        int min = numbers[0];

        // Проходим по остальным элементам
        for (int i = 1; i < numbers.length; i++) {
            if (numbers[i] < min) {
                min = numbers[i];
            }
        }

        return min;
    }
}
