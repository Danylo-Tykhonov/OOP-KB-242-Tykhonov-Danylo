import java.util.Arrays;

public class task13 {

    public static int[] removeLocalMaxima(int[] arr) {
        int n = arr.length;

        boolean[] remove = new boolean[n];
        int newLen = n;

        for (int i = 0; i < n; i++) {
            boolean isLocalMax;
            if (i == 0) {
                isLocalMax = arr[i] > arr[i + 1];
            } else if (i == n - 1) {
                isLocalMax = arr[i] > arr[i - 1];
            } else {
                isLocalMax = arr[i] > arr[i - 1] && arr[i] > arr[i + 1];
            }

            if (isLocalMax) {
                remove[i] = true;
                newLen--;
            }
        }

        int[] res = new int[newLen];
        int j = 0;
        for (int i = 0; i < n; i++) {
            if (!remove[i]) {
                res[j++] = arr[i];
            }
        }
        return res;
    }

    public static void main(String[] args) {
        int[] a = {18, 1, 3, 6, 7, -5};
        System.out.println(Arrays.toString(removeLocalMaxima(a))); // [1, 3, 6, -5]
    }
}