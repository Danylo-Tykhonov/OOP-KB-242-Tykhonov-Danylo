public class task11 {

    public static int sum(int[] arr) {
        if (arr == null || arr.length == 0) return 0;

        int s = 0;
        for (int x : arr) {
            if (x % 2 == 0) {
                s += x;
            }
        }
        return s;
    }

    public static void main(String[] args) {
        System.out.println(sum(new int[]{1, 2, 3, 4, 6}));
        System.out.println(sum(new int[]{}));
        System.out.println(sum(null));
    }
}