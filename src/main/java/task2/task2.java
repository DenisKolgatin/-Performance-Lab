package task2;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class task2 {

    public static void main(String[] args) {
        if (args.length != 2) {
            System.err.println("Ошибка: необходимо передать 2 аргумента");
            System.err.println("Использование: java task2 <file1.txt> <file2.txt>");
            return;
        }

        String ellipseFile = args[0];
        String pointsFile = args[1];

        try (Scanner ellipseScanner = new Scanner(new File(ellipseFile));
             Scanner pointsScanner = new Scanner(new File(pointsFile))) {

            // Читаем данные эллипса
            double cx = ellipseScanner.nextDouble();
            double cy = ellipseScanner.nextDouble();
            double rx = ellipseScanner.nextDouble();
            double ry = ellipseScanner.nextDouble();

            if (rx == 0 || ry == 0) {
                System.err.println("Ошибка: радиусы эллипса не могут быть равны нулю");
                return;
            }

            // Обрабатываем все точки
            while (pointsScanner.hasNextDouble()) {
                double px = pointsScanner.nextDouble();
                if (!pointsScanner.hasNextDouble()) break; // защита
                double py = pointsScanner.nextDouble();

                // Уравнение эллипса
                double value = Math.pow(px - cx, 2) / (rx * rx) +
                        Math.pow(py - cy, 2) / (ry * ry);

                final double EPS = 1e-9;

                if (Math.abs(value - 1.0) <= EPS) {
                    System.out.println(0); // на эллипсе
                } else if (value < 1.0) {
                    System.out.println(1); // внутри
                } else {
                    System.out.println(2); // снаружи
                }
            }

        } catch (FileNotFoundException e) {
            System.err.println("Файл не найден: " + e.getMessage());
        } catch (Exception e) {
            System.err.println("Ошибка при обработке данных: " + e.getMessage());
        }
    }
}