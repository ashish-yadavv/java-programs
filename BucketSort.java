import java.util.*;

public class BucketSort {

    public static void sort(float[] arr) {
        if (arr.length == 0) return;
        @SuppressWarnings("unchecked")
        List<Float>[] buckets = new List[arr.length];
        for (int i = 0; i < arr.length; i++) buckets[i] = new ArrayList<>();
        for (float num : arr) buckets[(int) (num * arr.length)].add(num);
        int idx = 0;
        for (List<Float> bucket : buckets) {
            Collections.sort(bucket);
            for (float num : bucket) arr[idx++] = num;
        }
    }

    public static void main(String[] args) {
        float[] arr = {0.42f, 0.32f, 0.23f, 0.52f, 0.25f, 0.47f, 0.51f};
        sort(arr);
        System.out.println(java.util.Arrays.toString(arr));
    }
}
