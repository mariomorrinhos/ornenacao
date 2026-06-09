public class InsertionSort {
public static void sort(int[] arr) {

for (int i = 1; i &lt; arr.length; i++) {
int key = arr[i];
int j = i - 1;
while (j &gt;= 0 &amp;&amp; arr[j] &gt; key) {
arr[j + 1] = arr[j];
j--;
}
arr[j + 1] = key;
}
}
}