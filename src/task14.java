import java.util.Arrays;

public class task14 {

    public static void cycleSwap(int[] array) {
        if (array == null || array.length <= 1) return;

        int last = array[array.length - 1];
        for (int i = array.length - 1; i > 0; i--) {
            array[i] = array[i - 1];
        }
        array[0] = last;
    }

    public static void cycleSwap(int[] array, int shift) {
        if (array == null || array.length <= 1) return;
        if (shift == 0) return;

        int n = array.length;
        shift %= n;

        int[] tmp = Arrays.copyOf(array, n);

        for (int i = 0; i < n; i++) {
            array[(i + shift) % n] = tmp[i];
        }
    }

    // (необов'язково) тест
    public static void main(String[] args) {
        int[] a = {1, 3, 2, 7, 4};
        cycleSwap(a);
        System.out.println(Arrays.toString(a)); // [4, 1, 3, 2, 7]

        int[] b = {1, 3, 2, 7, 4};
        cycleSwap(b, 3);
        System.out.println(Arrays.toString(b)); // [2, 7, 4, 1, 3]
    }
}