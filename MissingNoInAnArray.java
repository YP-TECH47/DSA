/**
 * MissingNoInAnArray
 */
class MissingNoInAnArray {
    public static void main(String[] args) {
        int[] arr = { 1, 2, 3, 5 };
        int sum = arr[arr.length - 1] * (arr[arr.length - 1] + 1) / 2;
        int s2 = 0;
        for (int i = 0; i < arr.length; i++) {
            s2 += arr[i];
        }
        System.out.println(sum - s2);
    }

}