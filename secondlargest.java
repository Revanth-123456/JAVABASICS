import java.util.Scanner;

public class secondlargest {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int[] a = new int[n];

        for (int i = 0; i < n; i++) {
            a[i] = sc.nextInt();
        }

        int p = Integer.MIN_VALUE;
        int vp = Integer.MIN_VALUE;

        for (int i = 0; i < n; i++) {
            if (a[i] > p) {
                vp = p;
                p = a[i];
            } else if (a[i] > vp && a[i] != p) {
                vp = a[i];
            }
        }

        if (vp == Integer.MIN_VALUE) {
            System.out.println("Second largest does not exist");
        } else {
            System.out.println(vp);
        }

        sc.close();
    }
}