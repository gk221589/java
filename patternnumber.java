class patternnumber {
    public static void main(String[] args) {
        int n = 5;
        int num = 1;
        boolean reverse = false;

        for (int i = 1; i <= n; i++) {
            if (reverse) {
                for (int j = 0; j < n; j++) {
                    System.out.print((num + n - j - 1) + " ");
                }
                num += n;
                reverse = false;
            } else {
                for (int j = 0; j < n; j++) {
                    System.out.print(num + " ");
                    num++;
                }
                reverse = true;
            }
			System.out.println();
        }
    }
}