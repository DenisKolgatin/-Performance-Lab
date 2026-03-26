package task4;

// Файл: task4/task4.java
import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Scanner;

public class task4 {
    public static void main(String[] args) {
        if (args.length < 1) return;

        List<Integer> nums = new ArrayList<>();
        try (Scanner scanner = new Scanner(new File(args[0]))) { // Файл как аргумент
            while (scanner.hasNextInt()) {
                nums.add(scanner.nextInt());
            }
        } catch (FileNotFoundException e) {
            System.err.println("File not found: " + e.getMessage());
            return;
        }

        if (nums.isEmpty()) return;

        // Находим медиану
        Collections.sort(nums);
        int median = nums.get(nums.size() / 2);
        int moves = 0;

        // Считаем количество шагов до медианы
        for (int num : nums) {
            moves += Math.abs(num - median);
        }

        // Проверяем ограничение в 20 ходов
        if (moves > 20) {
            System.out.println("20 ходов недостаточно для приведения всех элементов массива к одному числу");
        } else {
            System.out.println(moves);
        }
    }
}