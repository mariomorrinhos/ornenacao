import java.util.Arrays;
public class RadixSort {
public static void sort(int[] arr) {
int max = Arrays.stream(arr).max().getAsInt();
for (int exp = 1; max / exp &gt; 0; exp *= 10) {
countSort(arr, exp);
}
}
private static void countSort(int[] arr, int exp) {
int n = arr.length;
int[] output = new int[n];
int[] count = new int[10];
for (int i = 0; i &lt; n; i++) {
count[(arr[i] / exp) % 10]++;
}
for (int i = 1; i &lt; 10; i++) {
count[i] += count[i - 1];
}
for (int i = n - 1; i &gt;= 0; i--) {
output[count[(arr[i] / exp) % 10] - 1] = arr[i];
count[(arr[i] / exp) % 10]--;
}

for (int i = 0; i &lt; n; i++) {
arr[i] = output[i];
}
}
}