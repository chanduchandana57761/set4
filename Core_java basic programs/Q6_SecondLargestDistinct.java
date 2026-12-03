class Main {
    public static void main(String[] args) {
        int a[] = {12, 35, 1, 10, 34, 35};

        int largest = Integer.MIN_VALUE;
        int second = Integer.MIN_VALUE;
        boolean foundSecond = false;

        for (int i = 0; i < a.length; i++) {
            if (a[i] > largest) {
                if (largest != Integer.MIN_VALUE) {
                    second = largest;
                    foundSecond = true;
                }
                largest = a[i];
            } else if (a[i] < largest &&
                       (!foundSecond || a[i] > second)) {
                second = a[i];
                foundSecond = true;
            }
        }

        if (foundSecond) {
            System.out.println(second);
        } else {
            System.out.println("Second largest does not exist");
        }
    }
}
