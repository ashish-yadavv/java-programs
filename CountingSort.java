public class CountingSort {

    public static void sort(int[] arr) {
        if (arr.length == 0) return;
        int max = java.util.Arrays.stream(arr).max().getAsInt();
        int[] count = new int[max + 1];
        for (int num : arr) count[num]++;
        int idx = 0;
        for (int i = 0; i < count.length; i++) {
            while (count[i]-- > 0) arr[idx++] = i;
        }
    }

    public static void main(String[] args) {
        int[] arr = {9, 2, 5, 1, 7, 3, 8, 6, 0, 4};
        sort(arr);
        java.util.Arrays.stream(arr).forEach(i -> System.out.print(i + " "));
    }
}
