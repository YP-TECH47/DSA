class PrimeNumber {
    public static void main(String[] args) {
        int num = 8;
        boolean IsPrime = true;
        for (int i = 2; i < num; i++) {
            if (num % i == 0) {
                IsPrime = false;
                break;
            }
        }
        System.out.println(IsPrime);
    }
}
