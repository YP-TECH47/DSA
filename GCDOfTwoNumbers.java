/**
 * GCDOfTwoNumbers
 */
public class GCDOfTwoNumbers {

    public static void main(String[] args) {
        int a = 4;
        int b = 18;

        while (b > 0) {
            int temp = b;
            b = a % b;
            a = temp;
        }
        System.out.println(a);
    }
}
