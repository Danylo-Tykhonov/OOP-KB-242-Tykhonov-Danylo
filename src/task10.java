public class task10 {

    public static int max(int[] arr) {
        int m = arr[0];
        for (int i = 1; i < arr.length; i++) {
            if (arr[i] > m) m = arr[i];
        }
        return m;
    }

    public static void main(String[] args) {
        int[] a = {2, 4, 6, 9, 2};
        System.out.println(max(a)); // 9
    }
}