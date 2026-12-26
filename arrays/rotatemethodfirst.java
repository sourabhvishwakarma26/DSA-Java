package arrays;

public class rotatemethodfirst {
    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 4, 5, 6, 7};
        int[] arr2 = new int[arr.length];

        int j = 0;

        // 4th se 7th elements
        for (int i = 3; i < arr.length; i++) {
            arr2[j] = arr[i];
            j++;
        }

        // 1st se 3rd elements
        for (int i = 0; i < 3; i++) {
            arr2[j] = arr[i];
            j++;
        }

        for (int i = 0; i < arr2.length; i++) {
            System.out.print(arr2[i] + " ");
        }
    }
}
     