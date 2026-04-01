class SortAlgorithms {

    public static void selectionSort(int[] a, OpCounter c) {
        int n = a.length;
        for (int i = 0; i < n - 1; i++) {
            int min = i;
            for (int j = i + 1; j < n; j++) {
                c.comparisons++;
                if (a[j] < a[min]) min = j;
            }
            if (min != i) swap(a, i, min);
        }
    }

    public static void insertionSort(int[] a, OpCounter c) {
        int n = a.length;
        for (int i = 1; i < n; i++) {
            int key = a[i];
            int j = i - 1;
            while (j >= 0) {
                c.comparisons++;
                if (a[j] > key) {
                    a[j + 1] = a[j];
                    j--;
                } else {
                    break;
                }
            }
            a[j + 1] = key;
        }
    }

    public static void bubbleSort(int[] a, OpCounter c) {
        int n = a.length;
        boolean swapped;
        for (int i = 0; i < n - 1; i++) {
            swapped = false;
            for (int j = 0; j < n - 1 - i; j++) {
                c.comparisons++;
                if (a[j] > a[j + 1]) {
                    swap(a, j, j + 1);
                    swapped = true;
                }
            }
            if (!swapped) break;
        }
    }

    public static void mergeSort(int[] a, OpCounter c) {
        if (a.length < 2) return;
        int mid = a.length / 2;
        int[] left = new int[mid];
        int[] right = new int[a.length - mid];

        System.arraycopy(a, 0, left, 0, mid);
        System.arraycopy(a, mid, right, 0, a.length - mid);

        mergeSort(left, c);
        mergeSort(right, c);
        merge(a, left, right, c);
    }

    private static void merge(int[] a, int[] left, int[] right, OpCounter c) {
        int i = 0, j = 0, k = 0;
        while (i < left.length && j < right.length) {
            c.comparisons++;
            if (left[i] <= right[j]) a[k++] = left[i++];
            else a[k++] = right[j++];
        }
        while (i < left.length) a[k++] = left[i++];
        while (j < right.length) a[k++] = right[j++];
    }

    public static void quickSort(int[] a, int low, int high, OpCounter c) {
        if (low < high) {
            int p = partition(a, low, high, c);
            quickSort(a, low, p - 1, c);
            quickSort(a, p + 1, high, c);
        }
    }

    private static int partition(int[] a, int low, int high, OpCounter c) {
        int pivot = a[high];
        int i = (low - 1);
        for (int j = low; j < high; j++) {
            c.comparisons++;
            if (a[j] < pivot) {
                i++;
                swap(a, i, j);
            }
        }
        swap(a, i + 1, high);
        return i + 1;
    }

    public static void heapSort(int[] a, OpCounter c) {
        int n = a.length;
        for (int i = n / 2 - 1; i >= 0; i--) heapify(a, n, i, c);
        for (int i = n - 1; i > 0; i--) {
            swap(a, 0, i);
            heapify(a, i, 0, c);
        }
    }

    private static void heapify(int[] a, int n, int i, OpCounter c) {
        int largest = i;
        int l = 2 * i + 1;
        int r = 2 * i + 2;

        if (l < n) {
            c.comparisons++;
            if (a[l] > a[largest]) largest = l;
        }
        if (r < n) {
            c.comparisons++;
            if (a[r] > a[largest]) largest = r;
        }
        if (largest != i) {
            swap(a, i, largest);
            heapify(a, n, largest, c);
        }
    }

    private static void swap(int[] a, int i, int j) {
        int tmp = a[i];
        a[i] = a[j];
        a[j] = tmp;
    }

    public static boolean isSorted(int[] a) {
        for (int i = 1; i < a.length; i++) {
            if (a[i - 1] > a[i]) return false;
        }
        return true;
    }
}