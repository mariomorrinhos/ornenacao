public class TimSort {
static int MIN_MERGE = 32;
public static int minRunLength(int n) {
int r = 0;
while (n &gt;= MIN_MERGE) {
r |= (n &amp; 1);
n &gt;&gt;= 1;
}
return n + r;
}
public static void insertionSort(int[] arr, int left, int right) {
for (int i = left + 1; i &lt;= right; i++) {

int temp = arr[i];
int j = i - 1;
while (j &gt;= left &amp;&amp; arr[j] &gt; temp) {
arr[j + 1] = arr[j];
j--;
}
arr[j + 1] = temp;
}
}
public static void merge(int[] arr, int l, int m, int r) {
int len1 = m - l + 1, len2 = r - m;
int[] left = new int[len1];
int[] right = new int[len2];
for (int x = 0; x &lt; len1; x++) left[x] = arr[l + x];
for (int x = 0; x &lt; len2; x++) right[x] = arr[m + 1 + x];
int i = 0, j = 0, k = l;
while (i &lt; len1 &amp;&amp; j &lt; len2) {
if (left[i] &lt;= right[j]) {
arr[k] = left[i];
i++;
} else {
arr[k] = right[j];
j++;
}
k++;
}
while (i &lt; len1) arr[k++] = left[i++];
while (j &lt; len2) arr[k++] = right[j++];
}
public static void sort(int[] arr, int n) {
int minRun = minRunLength(n);
for (int i = 0; i &lt; n; i += minRun) {
insertionSort(arr, i, Math.min((i + MIN_MERGE - 1), (n - 1)));
}
for (int size = minRun; size &lt; n; size = 2 * size) {
for (int left = 0; left &lt; n; left += 2 * size) {
int mid = left + size - 1;
int right = Math.min((left + 2 * size - 1), (n - 1));
if (mid &lt; right) merge(arr, left, mid, right);
}
}
}
}