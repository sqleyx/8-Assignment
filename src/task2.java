import java.util.Scanner;

class Point {
    int x, y;

    double distance(Point p) {
        return Math.sqrt((x-p.x)*(x-p.x) + (y-p.y)*(y-p.y));
    }
}

public class task2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        Point a = new Point();
        Point b = new Point();

        a.x = sc.nextInt();
        a.y = sc.nextInt();

        b.x = sc.nextInt();
        b.y = sc.nextInt();

        System.out.printf("%.2f", a.distance(b));
    }
}
