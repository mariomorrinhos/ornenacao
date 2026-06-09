public class ShellSort {
	public static void sort(int[] arr) {
		int n = arr.length;

		for (int gap = n / 2; gap &gt; 0; gap /= 2) {
			for (int i = gap; i &lt; n; i++) {
				int temp = arr[i];
				int j;

				for (j = i; j &gt;= gap &amp;&amp; arr[j - gap] &gt; temp; j -= gap) {
					arr[j] = arr[j - gap];
				}
				arr[j] = temp;
			}
		}
	}
}