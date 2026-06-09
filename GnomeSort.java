public class GnomeSort {
public static void sort(int[] arr) {
int index = 0;
while (index &lt; arr.length) {
if (index == 0 || arr[index] &gt;= arr[index - 1]) {
index++;
} else {
int temp = arr[index];
arr[index] = arr[index - 1];
arr[index - 1] = temp;
index--;
}
}
}
}