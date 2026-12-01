import java.util.*;

class RightRotateArrayByKPlaces {
    public static void rotate(int[] arr, int s, int e) {
        int right = s;
        int left = e - 1;
        while (right < left) {
            int temp = arr[right];
            arr[right] = arr[left];
            arr[left] = temp;
            right++;
            left--;
        }
    }

    public static void main(String[] args) {
        int[] arr = { 1, 2, 3, 4, 5, 6 };
        int k = 3;
        rotate(arr, 0, arr.length);
        rotate(arr, 0, k);
        rotate(arr, k, arr.length);
        System.out.println(Arrays.toString(arr));
    }
}
