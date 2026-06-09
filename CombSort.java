public class CombSort {
public static void sort(int[] arr) {
int n = arr.length;
int gap = n;
boolean swapped = true;
while (gap &gt; 1 || swapped) {
gap = (int)(gap / 1.3);
if (gap &lt; 1) gap = 1;
swapped = false;
for (int i = 0; i &lt; n - gap; i++) {
if (arr[i] &gt; arr[i + gap]) {
int temp = arr[i];
arr[i] = arr[i + gap];
arr[i + gap] = temp;
swapped = true;
}
}
}
}
}