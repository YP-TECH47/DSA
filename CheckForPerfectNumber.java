class CheckForPerfectNumber {
    public static void main(String[] args) {
        int num = 6;
        int sum = 0;
        // 2 + 4 = 6
        for (int i = 1; i < num; i++) {
            if (num % i == 0) {
                sum += i;
            }
        }
        if (num == sum) {
            System.out.println("IsPerfect");
        } else {
            System.out.println("IsNot Perfect");
        }
    }
}
