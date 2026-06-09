public class MergeSort {
	public static void sort(int[] arr, int left, int right) {
		if (left &lt; right) {
			int mid = left + (right - left) / 2;
			sort(arr, left, mid);
			sort(arr, mid + 1, right);
			merge(arr, left, mid, right);
		}
	}

	private static void merge(int[] arr, int left, int mid, int right) {
		int n1 = mid - left + 1;
		int n2 = right - mid;
		int[] L = new int[n1];
		int[] R = new int[n2];
		for (int i = 0; i &lt; n1; ++i) L[i] = arr[left + i];
		for (int j = 0; j &lt; n2; ++j) R[j] = arr[mid + 1 + j];
		int i = 0, j = 0, k = left;
		while (i &lt; n1 &amp;&amp; j &lt; n2) {
			if (L[i] &lt;= R[j]) {
				arr[k] = L[i];
				i++;
			} else {
				arr[k] = R[j];
				j++;
			}
			k++;
		}		
			while (i &lt; n1) {
				arr[k] = L[i];
				i++;
				k++;
		}
			while (j &lt; n2) {
				arr[k] = R[j];
				j++;
				k++;
			}
	}
}