import java.util.Scanner;

class Circle {
    double radius;

    double area() {
        return 3.14 * radius * radius;
    }

    double circumference() {
        return 2 * 3.14 * radius;
    }
}

public class task6 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        for (int i = 0; i < n; i++) {
            Circle c = new Circle();

            c.radius = sc.nextDouble();

            System.out.printf("%.2f %.2f%n",
                    c.area(), c.circumference());
        }
    }
}

