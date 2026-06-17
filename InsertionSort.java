public class InsertionSort {

    public static void sort(int[] arr) {
        for (int i = 1; i < arr.length; i++) {
            int key = arr[i];
            int j = i - 1;
            while (j >= 0 && arr[j] > key) {
                arr[j + 1] = arr[j];
                j--;
            }
            arr[j + 1] = key;
        }
    }

    public static void main(String[] args) {
        int[] arr = {9, 2, 5, 1, 7, 3, 8, 6, 0, 4};
        sort(arr);
        java.util.Arrays.stream(arr).forEach(i -> System.out.print(i + " "));
    }
}
