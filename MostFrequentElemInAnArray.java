import java.util.HashMap;
import java.util.Map;

class MostFrequentElemInAnArray {
    public static void main(String[] args) {
        int[] arr = { 1, 1, 1, 1, 2, 2, 2, 3, 4 };
        Map<Integer, Integer> freqMap = new HashMap<>();
        int maxCount = 0;
        int elem = arr[0];
        for (int i = 0; i < arr.length; i++) {
            int count = freqMap.getOrDefault(arr[i], 0) + 1;
            freqMap.put(arr[i], count);
            if (count > maxCount) {
                maxCount = count;
                elem = arr[i];
            }
        }
        System.out.println(maxCount + " " + elem);

    }
}
