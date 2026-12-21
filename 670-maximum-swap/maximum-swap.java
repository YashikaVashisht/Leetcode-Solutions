
class Solution {
    public int maximumSwap(int num) {
        char[] arr = String.valueOf(num).toCharArray();

        int n = arr.length;

        for (int i = 0; i < n; i++) {
            int maxIndex = i;

            // Find the largest digit on the right
            for (int j = i + 1; j < n; j++) {
                if (arr[j] >= arr[maxIndex]) {
                    maxIndex = j;
                }
            }

            // If a bigger digit exists, swap
            if (arr[maxIndex] > arr[i]) {
                char temp = arr[i];
                arr[i] = arr[maxIndex];
                arr[maxIndex] = temp;

                break;
            }
        }

        return Integer.parseInt(new String(arr));
    }
}
