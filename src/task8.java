import java.util.Scanner;

class Fraction {
    int numerator, denominator;

    Fraction add(Fraction f) {
        Fraction result = new Fraction();

        result.numerator = numerator * f.denominator +
                f.numerator * denominator;

        result.denominator = denominator * f.denominator;

        int a = result.numerator;
        int b = result.denominator;

        while (b != 0) {
            int temp = b;
            b = a % b;
            a = temp;
        }

        result.numerator /= a;
        result.denominator /= a;

        return result;
    }
}

public class task8 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        Fraction f1 = new Fraction();
        Fraction f2 = new Fraction();

        f1.numerator = sc.nextInt();
        f1.denominator = sc.nextInt();

        f2.numerator = sc.nextInt();
        f2.denominator = sc.nextInt();

        Fraction sum = f1.add(f2);

        System.out.println(sum.numerator + "/" + sum.denominator);
    }
}
