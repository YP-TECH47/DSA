import java.util.Arrays;

class MoveAllZerosToEnd {
    public static void main(String[] args) {
        int[] arr = { 1, 0, 2, 0, 3, 4, 0, 5 };
        int j = -1;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == 0) {
                j = i;
                break;
            }
        }
        if (j != -1) {
            for (int i = j + 1; i < arr.length; i++) {
                if (arr[i] != 0) {
                    int temp = arr[j];
                    arr[j] = arr[i];
                    arr[i] = temp;
                    j++;
                }
            }

        }

        System.out.println(Arrays.toString(arr));
    }
}
