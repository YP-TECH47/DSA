class CountNoOfOddDigitsInANumber {
    public static void main(String[] args) {
        int num = 121;
        int cnt = 0;
        String temp = Integer.toString(num);
        for (int i = 0; i < temp.length(); i++) {
            if (temp.charAt(i) % 2 != 0) {
                cnt++;
            }
        }
        System.out.println(cnt);
    }
}
