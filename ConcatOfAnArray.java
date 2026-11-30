import java.util.*;

class ConcatOfAnArray {

    public static void main(String[] args) {
        int[] arr = { 1, 2, 3, 4, 5, 6 };
        int[] res = new int[2 * arr.length];

        for (int i = 0; i < arr.length; i++) {
            res[i] = arr[i];
            res[arr.length + i] = arr[i];
        }
        System.out.println(Arrays.toString(res));
    }
}
