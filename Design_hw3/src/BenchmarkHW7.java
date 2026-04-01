import java.io.FileWriter;
import java.util.Random;

public class BenchmarkHW7 {


    private static final int[] SIZES = {1000, 5000, 10000, 20000, 50000, 100000};
    private static final int TRIALS = 5;

    public static void main(String[] args) throws Exception {

        try (FileWriter timeOut = new FileWriter("hw7_times.csv");
             FileWriter opOut = new FileWriter("hw7_ops.csv")) {

            // Headers for the two files
            timeOut.write("Size,Selection,Insertion,Bubble,Merge,Quick,Heap\n");
            opOut.write("Size,Selection,Insertion,Bubble,Merge,Quick,Heap\n");

            Random rnd = new Random();
            OpCounter c = new OpCounter();

            for (int n : SIZES) {
                long selTime = 0, insTime = 0, bubTime = 0, mTime = 0, qTime = 0, hTime = 0;
                long selComp = 0, insComp = 0, bubComp = 0, mComp = 0, qComp = 0, hComp = 0;

                for (int t = 0; t < TRIALS; t++) {
                    int[] base = new int[n];
                    for (int i = 0; i < n; i++) {
                        base[i] = rnd.nextInt();
                    }

                    Result rSel = runOnce(base, c, "SELECTION");
                    Result rIns = runOnce(base, c, "INSERTION");
                    Result rBub = runOnce(base, c, "BUBBLE");
                    Result rM = runOnce(base, c, "MERGE");
                    Result rQ = runOnce(base, c, "QUICK");
                    Result rH = runOnce(base, c, "HEAP");

                    selTime += rSel.timeNs; selComp += rSel.comparisons;
                    insTime += rIns.timeNs; insComp += rIns.comparisons;
                    bubTime += rBub.timeNs; bubComp += rBub.comparisons;

                    mTime += rM.timeNs; mComp += rM.comparisons;
                    qTime += rQ.timeNs; qComp += rQ.comparisons;
                    hTime += rH.timeNs; hComp += rH.comparisons;
                }

                // Write one row to the times file
                timeOut.write(n + "," + (selTime/TRIALS) + "," + (insTime/TRIALS) + "," + (bubTime/TRIALS) + "," +
                        (mTime/TRIALS) + "," + (qTime/TRIALS) + "," + (hTime/TRIALS) + "\n");

                // Write one row to the ops file
                opOut.write(n + "," + (selComp/TRIALS) + "," + (insComp/TRIALS) + "," + (bubComp/TRIALS) + "," +
                        (mComp/TRIALS) + "," + (qComp/TRIALS) + "," + (hComp/TRIALS) + "\n");

                System.out.println("Finished size: " + n);
            }
        }
        System.out.println("Done! Two files created.");
    }

    static class Result {
        long timeNs;
        long comparisons;

        Result(long timeNs, long comparisons) {
            this.timeNs = timeNs;
            this.comparisons = comparisons;
        }
    }

    private static Result runOnce(int[] base, OpCounter c, String alg) {
        int[] a = base.clone();
        c.reset();

        long start = System.nanoTime();

        if (alg.equals("SELECTION")) SortAlgorithms.selectionSort(a, c);
        else if (alg.equals("INSERTION")) SortAlgorithms.insertionSort(a, c);
        else if (alg.equals("BUBBLE")) SortAlgorithms.bubbleSort(a, c);
        else if (alg.equals("MERGE")) SortAlgorithms.mergeSort(a, c);
        else if (alg.equals("QUICK")) SortAlgorithms.quickSort(a, 0, a.length - 1, c);
        else if (alg.equals("HEAP")) SortAlgorithms.heapSort(a, c);

        long end = System.nanoTime();

        if (!SortAlgorithms.isSorted(a)) {
            throw new RuntimeException("Array is not sorted");
        }

        return new Result(end - start, c.comparisons);
    }
}