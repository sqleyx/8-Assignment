import java.util.Scanner;

class Temperature {
    String city;
    int value;

    int getTemperature() {
        return value;
    }
}

public class task4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        Temperature[] cities = new Temperature[n];

        int max = -1000;

        for (int i = 0; i < n; i++) {
            cities[i] = new Temperature();

            cities[i].city = sc.next();
            cities[i].value = sc.nextInt();

            if (cities[i].getTemperature() > max) {
                max = cities[i].getTemperature();
            }
        }

        for (int i = 0; i < n; i++) {
            if (cities[i].value == max) {
                System.out.println(cities[i].city + " " + cities[i].value);
            }
        }
    }
}

