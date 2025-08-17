import java.util.Scanner;

public class Repetitions {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.next();
        sc.close();
        int max = 1;
        int count = 1;
        char ch = s.charAt(0);

        for(int i = 1; i < s.length(); i++) {
            if(ch  == s.charAt(i)) {
                count++;
            }
            else {
                ch = s.charAt(i);
                count = 1;
            }
            max = Math.max(max, count);
        }
        System.out.print(max);
    }
}
