import java.util.Scanner;

public class MissingNumber {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        long n = sc.nextLong();

        long sum = (n * (n + 1)) / 2;

        for(long i = 0; i < n - 1; i++) {
            sum -= sc.nextLong();
        }
        sc.close();

        System.out.print(sum);
    }
}
