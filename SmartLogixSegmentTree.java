import java.util.*;

public class SmartLogixSegmentTree {
    private double[] tree;
    private int n;

    public SmartLogixSegmentTree(double[] arr) {
        this.n = arr.length;
        this.tree = new double[4 * n];
        build(arr, 0, 0, n - 1);
    }

    private void build(double[] arr, int node, int start, int end) {
        if (start == end) {
            tree[node] = arr[start];
            return;
        }
        int mid = start + (end - start) / 2;
        int leftChild = 2 * node + 1;
        int rightChild = 2 * node + 2;

        build(arr, leftChild, start, mid);
        build(arr, rightChild, mid + 1, end);
        tree[node] = Math.max(tree[leftChild], tree[rightChild]);
    }

    public double query(int L, int R) {
        return queryRec(0, 0, n - 1, L, R);
    }

    private double queryRec(int node, int start, int end, int L, int R) {
        if (R < start || end < L) {
            return Double.NEGATIVE_INFINITY;
        }
        if (L <= start && end <= R) {
            return tree[node];
        }
        int mid = start + (end - start) / 2;
        double leftAns = queryRec(2 * node + 1, start, mid, L, R);
        double rightAns = queryRec(2 * node + 2, mid + 1, end, L, R);
        return Math.max(leftAns, rightAns);
    }

    public void update(int idx, double val) {
        updateRec(0, 0, n - 1, idx, val);
    }

    private void updateRec(int node, int start, int end, int idx, double val) {
        if (start == end) {
            tree[node] = val;
            return;
        }
        int mid = start + (end - start) / 2;
        if (idx <= mid) {
            updateRec(2 * node + 1, start, mid, idx, val);
        } else {
            updateRec(2 * node + 2, mid + 1, end, idx, val);
        }
        tree[node] = Math.max(tree[2 * node + 1], tree[2 * node + 2]);
    }

    public double[] getFullTreeArray() {
        return this.tree;
    }

    public static void main(String[] args) {
        double[] metrics = {4.2, 4.8, 3.9, 4.5, 4.7, 3.1, 5.0, 4.1};
        System.out.println("SEGMENT TREE INITIALIZATION (SmartLogix Analytics Engine)");
        System.out.println("Initial warehouse volume factors:\n" + Arrays.toString(metrics));

        SmartLogixSegmentTree segTree = new SmartLogixSegmentTree(metrics);
        
        System.out.println("\nSegment Tree Array Representation: " + Arrays.toString(cleanTreeDisplay(segTree.getFullTreeArray())));

        System.out.println("\n--- Query Execution 1 ---");
        int L = 2, R = 5;
        System.out.println("Processing Interval Range Query for Window [" + L + ", " + R + "]...");
        System.out.println("Result -> Maximum load value found within window [" + L + ", " + R + "]: " + segTree.query(L, R));

        System.out.println("\n--- Live Data Update Trigger ---");
        int updateIndex = 5;
        double newVolume = 4.9;
        System.out.println("Updating Logistics hub performance metric at index offset " + updateIndex + " to: " + newVolume);
        segTree.update(updateIndex, newVolume);

        System.out.println("Segment Tree Array Representation: " + Arrays.toString(cleanTreeDisplay(segTree.getFullTreeArray())));

        System.out.println("\n--- Query Execution 2 (Post-Update Verification) ---");
        System.out.println("Processing Interval Range Query for Window [" + L + ", " + R + "]...");
        System.out.println("Result -> Updated maximum performance value found within window [" + L + ", " + R + "]: " + segTree.query(L, R));

        System.out.println("\nProcess finished with exit code 0");
    }

    private static double[] cleanTreeDisplay(double[] fullTree) {
        double[] display = new double[32];
        for(int i = 0; i < display.length; i++) {
            if(i < fullTree.length && fullTree[i] != Double.NEGATIVE_INFINITY) {
                display[i] = Math.round(fullTree[i] * 10.0) / 10.0;
            } else {
                display[i] = 0.0;
            }
        }
        return display;
    }
}
