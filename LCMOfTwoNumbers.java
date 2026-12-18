/**
 * LCMOfTwoNumbers
 */
public class LCMOfTwoNumbers {

    public static void main(String[] args) {
        int a = 4;
        int b = 6;
        int max = Math.max(a, b);
        while (true) {
            if (max % a == 0 && max % b == 0) {
                System.out.println(max);
                break;
            }
            max++;

        }
    }
}