public class ArraysHomework {

    public static void task1(int[] n) {
        for (int i = 0; i < n.length; i++) {
            if (n[i] > 0) {
                System.out.print(n[i] + " ");
            }
        }
        System.out.println();
    }

    public static void task2(short[] s) {
        for (int i = s.length - 1; i >= 0; i--) {
            System.out.print(s[i] + " ");
        }
        System.out.println();
    }

    public static void task3(long[] l) {
        long max = l[0];
        for (int i = 1; i < l.length; i++) {
            if (l[i] > max) {
                max = l[i];
            }
        }
        System.out.println(max);
    }

    public static void task4(float[] f) {
        float min = f[0];
        for (int i = 1; i < f.length; i++) {
            if (f[i] < min) {
                min = f[i];
            }
        }
        System.out.println(min);
    }

    public static void task5(int[] n) {
        int[] m = new int[n.length];
        for (int i = 0; i < n.length; i++) {
            m[i] = n[i];
        }
        printArray(m);
    }

    public static void task6() {
        int[] a = {1, 5, 6, 4, 7};
        int[] b = {7, 4, 2, 3, 5};
        int[] c = new int[a.length];

        for (int i = 0; i < a.length; i++) {
            c[i] = a[i] + b[i];
        }
        printArray(c);
    }

    public static void task7(int[] a, int k) {
        int count = 0;
        for (int i = 0; i < a.length; i++) {
            if (a[i] == k) {
                count++;
            }
        }
        System.out.println(count);
    }

    public static void task8(int[] a) {
        for (int i = 0; i < a.length - 2; i++) {
            for (int j = i + 1; j < a.length - 1; j++) {
                for (int k = j + 1; k < a.length; k++) {
                    System.out.println("{" + a[i] + ", " + a[j] + ", " + a[k] + "}");
                }
            }
        }
    }

    public static void task9(int[] a) {
        for (int i = 0; i < a.length - 1; i++) {
            for (int j = i + 1; j < a.length; j++) {
                if (a[i] < a[j]) {
                    int temp = a[i];
                    a[i] = a[j];
                    a[j] = temp;
                }
            }
        }
        printArray(a);
    }

    public static void task10(int[] a) {
        int[] b = new int[a.length];
        int k = 0;
        for (int i = 0; i < a.length; i++) {
            if (a[i] % 2 == 0) {
                b[k] = a[i];
                k++;
            }
        }

        for (int i = 0; i < a.length; i++) {
            if (a[i] % 2 != 0) {
                b[k] = a[i];
                k++;
            }
        }
        printArray(b);
    }

    public static void task11(double[] a) {
        int count = 0;
        for (int i = 0; i < a.length; i++) {
            if (a[i] != 0) {
                count++;
            }
        }

        double[] b = new double[count];
        int k = 0;
        for (int i = 0; i < a.length; i++) {
            if (a[i] != 0) {
                b[k] = a[i];
                k++;
            }
        }

        for (int i = 0; i < b.length; i++) {
            System.out.print(b[i] + " ");
        }
        System.out.println();
    }

    public static void task12(int[] a) {
        if (a.length == 0) {
            return;
        }

        int start = 0;
        int length = 1;
        int maxStart = 0;
        int maxLength = 1;

        for (int i = 1; i < a.length; i++) {
            if (a[i] >= a[i - 1]) {
                length++;
            } else {
                start = i;
                length = 1;
            }

            if (length > maxLength) {
                maxLength = length;
                maxStart = start;
            }
        }

        for (int i = maxStart; i < maxStart + maxLength; i++) {
            System.out.print(a[i] + " ");
        }
        System.out.println();
    }

    public static void task13(int[] a) {
        int n = 0;
        for (int i = 0; i < a.length; i++) {
            n = n * 2 + a[i];
        }
        System.out.println(n);
    }

    public static void task14(int[][] a) {
        for (int i = 0; i < a.length; i++) {
            for (int j = i + 1; j < a[i].length; j++) {
                System.out.print(a[i][j] + " ");
            }
        }
        System.out.println();
    }

    public static void task15(int[][] a) {
        for (int i = 0; i < a.length; i++) {
            for (int j = i + 1; j < a.length; j++) {
                int temp = a[i][j];
                a[i][j] = a[j][i];
                a[j][i] = temp;
            }
        }

        for (int i = 0; i < a.length; i++) {
            printArray(a[i]);
        }
    }

    public static void task16(int[][] a) {
        for (int i = 0; i < a.length; i++) {
            int sum = 0;
            for (int j = 0; j < a[i].length; j++) {
                sum = sum + a[i][j];
            }

            if (sum % 2 != 0) {
                System.out.println("NO");
                return;
            }
        }
        System.out.println("YES");
    }

    public static void printArray(int[] a) {
        for (int i = 0; i < a.length; i++) {
            System.out.print(a[i] + " ");
        }
        System.out.println();
    }

    public static void main(String[] args) {
        task1(new int[]{1, -5, 6, -4, 0, 7});
        task2(new short[]{2, 5, 7});
        task3(new long[]{12, 54, 8, 91, 32});
        task4(new float[]{2.5f, 1.3f, 7.2f, 4.1f});

        task5(new int[]{1, 2, 3, 4, 5});
        task6();
        task7(new int[]{1, 5, 6, 4, 5}, 5);

        task8(new int[]{1, 5, 6, 4});
        task9(new int[]{1, 5, 6, 4, 7});
        task10(new int[]{1, 5, 6, 4, 9, 7, 1});
        task11(new double[]{1, 0, 6, 4, 9, 0, 0});

        task12(new int[]{1, 5, 6, 4, 9, 0, 4, 7, 7, 9, 1});
        task13(new int[]{1, 1, 0, 0, 1, 1});

        int[][] a = {
            {1, 2, 3},
            {4, 5, 6},
            {7, 8, 9}
        };

        task14(a);
        task15(a);

        int[][] b = {
            {1, -1, 0, 0},
            {2, -2, 1, -1},
            {9, 7, 1, -17}
        };

        task16(b);

        int[][] c = {
            {1, 2, 0, 0},
            {2, -2, 1, -1},
            {9, 7, 1, -17}
        };
        task16(c);
    }
}