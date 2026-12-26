package arrays;

public class mergetwoarray {

    public static void main(String[] args) {

        int[] a = {1, 4, 5, 6, 9, 12};
        int[] b = {3, 5, 5, 8, 12, 43};

        int[] c = new int[a.length + b.length];

        merge(a, b, c);

        // Print merged array
        for (int x : c) {
            System.out.print(x + " ");
        }
    }

    public static void merge(int[] a, int[] b, int[] c) {

        int n = a.length;
        int n2 = b.length;

        int i = 0;
        int j = 0;
        int k = 0;

        // Compare both arrays
        while (i < n && j < n2) {

            if (a[i] < b[j]) {
                c[k] = a[i];
                i++;
            } else {
                c[k] = b[j];
                j++;
            }

            k++;
        }

        // Copy remaining elements of array a
        while (i < n) {
            c[k] = a[i];
            i++;
            k++;
        }

        // Copy remaining elements of array b
        while (j < n2) {
            c[k] = b[j];
            j++;
            k++;
        }
    }
}