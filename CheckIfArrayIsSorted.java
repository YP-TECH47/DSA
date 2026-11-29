class CheckIfArrayIsSorted {
    public static void main(String[] args) {
        int[] arr = { 1, 2, 3, 4, 5, 6, 7, 8, 9, 9 };
        boolean IsSorted = true;

        for (int i = 1; i < arr.length; i++) {
            if (arr[i] < arr[i - 1]) {
                IsSorted = false;
                break;
            }

        }
        System.out.println(IsSorted);
    }
}
