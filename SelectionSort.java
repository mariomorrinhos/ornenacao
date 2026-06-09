public class SelectionSort {
public static void sort(int[] arr) {
int n = arr.length;
for (int i = 0; i &lt; n - 1; i++) {
int minIdx = i;
for (int j = i + 1; j &lt; n; j++) {
if (arr[j] &lt; arr[minIdx]) {
minIdx = j;
}
}
int temp = arr[minIdx];
arr[minIdx] = arr[i];
arr[i] = temp;
}

}
}