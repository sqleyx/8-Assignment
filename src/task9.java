import java.util.Scanner;

class Employee {
    String name;
    int salary;
}

public class task9 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        Employee[] e = new Employee[n];

        int sum = 0;

        for (int i = 0; i < n; i++) {
            e[i] = new Employee();

            e[i].name = sc.next();
            e[i].salary = sc.nextInt();

            sum += e[i].salary;
        }

        double average = (double) sum / n;

        for (int i = 0; i < n; i++) {
            if (e[i].salary > average) {
                System.out.println(e[i].name);
            }
        }
    }
}

