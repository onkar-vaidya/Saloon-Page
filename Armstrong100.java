class Armstrong100 {
    public static void main(String[] args) {
        for (int i = 1; i <= 100; i++) {
            int n = i, sum = 0;
            int d = String.valueOf(i).length();
            while (n > 0) {
                int r = n % 10;
                sum += Math.pow(r, d);
                n /= 10;
            }
            if (sum == i) System.out.print(i + " ");
        }
    }
}
