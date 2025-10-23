import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int n = scanner.nextInt();

        // الحل الأمثل: نستخدم 4 و (n-4) إذا كان n-4 غير أولي
        // أو نستخدم 6 و (n-6) إذا كان n-6 غير أولي، وهكذا

        if (n % 2 == 0) {
            System.out.println(4 + " " + (n - 4));
        } else {
            System.out.println(9 + " " + (n - 9));
        }

        scanner.close();
    }
}