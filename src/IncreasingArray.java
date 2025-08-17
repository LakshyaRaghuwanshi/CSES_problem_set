import java.util.Scanner;

public class IncreasingArray {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        long n = sc.nextLong();
        long[] nums = new long[(int)n];
        for(long i = 0; i < n; i++) {
            nums[(int)i] = sc.nextLong();
        }
        sc.close();

        long steps = 0;

        for (long i = 0; i < n - 1; i++) {
            if(nums[(int)i] > nums[(int)i+1]) {
                long diff = nums[(int)i] - nums[(int)i+1];
                nums[(int)i+1] += diff;
                steps += diff;
            }
        }
        System.out.println(steps);
    }
}
