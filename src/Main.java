import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Nhap vao so: ");
        int gh = sc.nextInt();

        int n = 2;

        while (n < gh) {
            boolean laSoNguyenTo = true;

            for (int i = 2; i <= Math.sqrt(n); i++) {
                if (n % i == 0) {
                    laSoNguyenTo = false;
                    break;
                }
            }

            if (laSoNguyenTo) {
                System.out.print(n + " ");
            }

            n++;
        }
    }
}