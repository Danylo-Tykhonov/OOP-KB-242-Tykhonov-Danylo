import java.util.Arrays;

public class task12 {

    public static boolean[] getSumCheckArray(int[] arr) {
        boolean[] res = new boolean[arr.length];

        for (int i = 2; i < arr.length; i++) {
            res[i] = (arr[i] == arr[i - 1] + arr[i - 2]);
        }
        return res;
    }

    public static void main(String[] args) {
        int[] a = {1, -1, 0, 4, 6, 10, 15, 25};
        System.out.println(Arrays.toString(getSumCheckArray(a)));
    }
}