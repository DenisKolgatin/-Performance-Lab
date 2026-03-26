package task1;

public class task1 {

    public static void main(String[] args) {

        if (args.length != 4) {
            System.out.println("Ошибка: необходимо передать 4 аргумента командной строки: n1 m1 n2 m2");
            return;
        }

        int n1 = Integer.parseInt(args[0]);
        int m1 = Integer.parseInt(args[1]);
        int n2 = Integer.parseInt(args[2]);
        int m2 = Integer.parseInt(args[3]);

        System.out.println(getPath(n1, m1) + getPath(n2, m2));
    }

    private static String getPath(int n, int m) {

        StringBuilder path = new StringBuilder();
        int current = 1;

        do {
            path.append(current);
            current = (current + m - 2) % n + 1;
        } while (current != 1);

        return path.toString();
    }
}