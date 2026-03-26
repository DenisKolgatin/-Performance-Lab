package task2;

// Файл: task2/task2.java
import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class task2 {
    public static void main(String[] args) {
        if (args.length < 2) return;

        try (Scanner ellipseScanner = new Scanner(new File(args[0])); // 1 аргумент
             Scanner pointsScanner = new Scanner(new File(args[1]))) { // 2 аргумент

            double cx = ellipseScanner.nextDouble();
            double cy = ellipseScanner.nextDouble();
            double rx = ellipseScanner.nextDouble();
            double ry = ellipseScanner.nextDouble();

            while (pointsScanner.hasNextDouble()) {
                double px = pointsScanner.nextDouble();
                double py = pointsScanner.nextDouble();

                // Уравнение эллипса
                double value = Math.pow(px - cx, 2) / Math.pow(rx, 2) + Math.pow(py - cy, 2) / Math.pow(ry, 2);

                if (Math.abs(value - 1.0) < 1e-6) {
                    System.out.println(0); // На окружности
                } else if (value < 1.0) {
                    System.out.println(1); // Внутри
                } else {
                    System.out.println(2); // Снаружи
                }
            }
        } catch (FileNotFoundException e) {
            System.err.println("File not found: " + e.getMessage());
        }
    }
}