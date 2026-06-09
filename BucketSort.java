import java.util.ArrayList;
import java.util.Collections;
public class BucketSort {
public static void sort(float[] arr) {
int n = arr.length;
if (n &lt;= 0) return;
ArrayList&lt;Float&gt;[] buckets = new ArrayList[n];
for (int i = 0; i &lt; n; i++) {
buckets[i] = new ArrayList&lt;Float&gt;();
}
for (int i = 0; i &lt; n; i++) {
int bucketIndex = (int) arr[i] * n;
buckets[bucketIndex].add(arr[i]);
}
for (int i = 0; i &lt; n; i++) {
Collections.sort(buckets[i]);
}
int index = 0;
for (int i = 0; i &lt; n; i++) {
for (int j = 0; j &lt; buckets[i].size(); j++) {
arr[index++] = buckets[i].get(j);
}
}
}
}