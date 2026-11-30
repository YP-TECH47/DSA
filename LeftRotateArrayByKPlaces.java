import java.util.*;

class LeftRotateArrayByKPlaces {
    public static void reverse(int[] arr, int s, int e) {
        int right = s;
        int left = e - 1;

        while (right < left) {
            int temp = arr[left];
            arr[left] = arr[right];
            arr[right] = temp;
            right++;
            left--;
        }
    }

    public static void main(String[] args) {
        int[] arr = { 1, 2, 3, 4, 5, 6, 7, 8 };
        int k = 2;
        reverse(arr, 0, k);
        reverse(arr, k, arr.length);
        reverse(arr, 0, arr.length);
        System.out.println(Arrays.toString(arr));

    }
}
