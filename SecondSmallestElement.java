/**
 * SecondSmallestElement
 */
public class SecondSmallestElement {

    public static void main(String[] args) {
        int[] arr = { 5, 4, 3, 2, 1, 0 };
        int smallest = arr[0];
        int Sec_smallest = 0;

        for (int i = 1; i < arr.length; i++) {
            if (smallest > arr[i]) {
                Sec_smallest = smallest;
                smallest = arr[i];
            }

        }
        System.out.println(Sec_smallest);
    }
}