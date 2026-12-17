import java.util.Scanner;

class Book {
    String title;
    String author;
    int year;
}

public class task10 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        Book[] books = new Book[n];

        for (int i = 0; i < n; i++) {
            books[i] = new Book();

            books[i].title = sc.next();
            books[i].author = sc.next();
            books[i].year = sc.nextInt();
        }

        for (int i = 0; i < n; i++) {
            if (books[i].year > 2000) {
                System.out.println(books[i].title + " " +
                        books[i].author + " " +
                        books[i].year);
            }
        }
    }
}

