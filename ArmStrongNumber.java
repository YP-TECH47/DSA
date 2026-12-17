class ArmStrongNumber {
    public static void main(String[] args) {
        int s = 153;
        int compare = s;
        int sum = 0;
        boolean IsArmStrong = false;
        int power = String.valueOf(s).length();
        while (s > 0) {
            int digits = s % 10;
            sum += Math.pow(digits, power);
            s = s / 10;
        }
        if (compare == sum) {
            IsArmStrong = true;
        }
        System.out.println(IsArmStrong);
    }
}
