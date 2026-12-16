class PalindromeNumber {
    public static void main(String[] args) {
        int num = 121;
        String s = Integer.toString(num);
        String res = "";

        for (int i = s.length()-1; i >= 0; i--) {
            res += s.charAt(i);

        }
        if (s.equals(res)) {
            System.out.println(true);
        } else {
            System.out.println(false);
        }
    }
}
