
import java.util.Scanner;

class Student {
    String name;
    int math, physics, chemistry;

    double average() {
        return (math + physics + chemistry) / 3.0;
    }

    boolean hasPassed() {
        return math >= 50 && physics >= 50 && chemistry >= 50;
    }
}

public class task7 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        for (int i = 0; i < n; i++) {
            Student s = new Student();

            s.name = sc.next();
            s.math = sc.nextInt();
            s.physics = sc.nextInt();
            s.chemistry = sc.nextInt();

            if (s.hasPassed()) {
                System.out.println(s.name + " " + s.average());
            }
        }
    }
}
