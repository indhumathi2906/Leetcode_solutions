package RangeQuery_P5_FallingSquares;

import java.util.*;

/**
 * LeetCode 699: Falling Squares
 * Drop axis-aligned squares [left, sideLength] and return the running maximum height
 * of the skyline after each drop.
 */
public class RangeQuery_P5_FallingSquares {

    private int[] compressCoordinates(int[][] positions) {
        int n = positions.length;
        int[] raw = new int[2 * n];
        for (int i = 0; i < n; i++) {
            raw[2 * i] = positions[i][0];
            // Use [left, left + side - 1] closed span so edge-touching squares remain disjoint
            raw[2 * i + 1] = positions[i][0] + positions[i][1] - 1;
        }
        Arrays.sort(raw);
        int uniq = 0;
        for (int x : raw) {
            if (uniq == 0 || raw[uniq - 1] != x) raw[uniq++] = x;
        }
        return Arrays.copyOf(raw, uniq);
    }

    /**
     * Approach 1: Coordinate-Compressed Lazy Max Segment Tree.
     * Time Complexity: O(N log N), Space Complexity: O(N).
     */
    public List<Integer> fallingSquares(int[][] positions) {
        List<Integer> ans = new ArrayList<>();
        if (positions == null || positions.length == 0) return ans;

        int[] coords = compressCoordinates(positions);
        int m = coords.length;
        int[] tree = new int[4 * m];
        int[] lazy = new int[4 * m];

        int maxSkyline = 0;
        for (int[] sq : positions) {
            int l = Arrays.binarySearch(coords, sq[0]);
            int r = Arrays.binarySearch(coords, sq[0] + sq[1] - 1);
            int baseHeight = queryMax(tree, lazy, 1, 0, m - 1, l, r);
            int newHeight = baseHeight + sq[1];
            updateRange(tree, lazy, 1, 0, m - 1, l, r, newHeight);
            maxSkyline = Math.max(maxSkyline, newHeight);
            ans.add(maxSkyline);
        }
        return ans;
    }

    private void pushDown(int[] tree, int[] lazy, int node) {
        if (lazy[node] != 0) {
            int v = lazy[node];
            tree[node << 1] = v;
            lazy[node << 1] = v;
            tree[(node << 1) | 1] = v;
            lazy[(node << 1) | 1] = v;
            lazy[node] = 0;
        }
    }

    private int queryMax(int[] tree, int[] lazy, int node, int l, int r, int ql, int qr) {
        if (ql <= l && r <= qr) return tree[node];
        pushDown(tree, lazy, node);
        int mid = l + (r - l) / 2;
        int res = 0;
        if (ql <= mid) res = Math.max(res, queryMax(tree, lazy, node << 1, l, mid, ql, qr));
        if (qr > mid) res = Math.max(res, queryMax(tree, lazy, (node << 1) | 1, mid + 1, r, ql, qr));
        return res;
    }

    private void updateRange(
            int[] tree, int[] lazy, int node, int l, int r, int ql, int qr, int val) {
        if (ql <= l && r <= qr) {
            tree[node] = val;
            lazy[node] = val;
            return;
        }
        pushDown(tree, lazy, node);
        int mid = l + (r - l) / 2;
        if (ql <= mid) updateRange(tree, lazy, node << 1, l, mid, ql, qr, val);
        if (qr > mid) updateRange(tree, lazy, (node << 1) | 1, mid + 1, r, ql, qr, val);
        tree[node] = Math.max(tree[node << 1], tree[(node << 1) | 1]);
    }

    /**
     * Approach 2: Interval Overlap Linear Scan.
     * Simple O(N^2) solution ideal when N <= 1000.
     */
    public List<Integer> fallingSquaresLinear(int[][] positions) {
        int n = positions.length;
        int[] heights = new int[n];
        List<Integer> ans = new ArrayList<>(n);
        int best = 0;

        for (int i = 0; i < n; i++) {
            int l1 = positions[i][0];
            int r1 = l1 + positions[i][1];
            int base = 0;
            for (int j = 0; j < i; j++) {
                int l2 = positions[j][0];
                int r2 = l2 + positions[j][1];
                // Strict inequalities ensure squares sharing only a vertical boundary do not stack
                if (l1 < r2 && l2 < r1) {
                    base = Math.max(base, heights[j]);
                }
            }
            heights[i] = base + positions[i][1];
            best = Math.max(best, heights[i]);
            ans.add(best);
        }
        return ans;
    }

    /**
     * Approach 3: TreeMap Skyline Contour Maintenance.
     * Stores piecewise-constant heights by interval start key.
     */
    public List<Integer> fallingSquaresTreeMap(int[][] positions) {
        TreeMap<Integer, Integer> contour = new TreeMap<>();
        contour.put(0, 0);
        List<Integer> ans = new ArrayList<>(positions.length);
        int maxH = 0;

        for (int[] sq : positions) {
            int l = sq[0];
            int r = l + sq[1];
            int base = 0;
            Integer start = contour.floorKey(l);
            int endHeight = contour.floorEntry(r).getValue();

            Map.Entry<Integer, Integer> cur = contour.floorEntry(l);
            List<Integer> toRemove = new ArrayList<>();
            while (cur != null && cur.getKey() < r) {
                base = Math.max(base, cur.getValue());
                if (cur.getKey() > l) {
                    toRemove.add(cur.getKey());
                }
                cur = contour.higherEntry(cur.getKey());
            }
            for (int key : toRemove) contour.remove(key);

            int top = base + sq[1];
            contour.put(l, top);
            contour.putIfAbsent(r, endHeight);
            if (start != null && contour.get(r) == null) {
                contour.put(r, endHeight);
            }
            maxH = Math.max(maxH, top);
            ans.add(maxH);
        }
        return ans;
    }

    /**
     * Helper: Return only the final maximum skyline height after all squares settle.
     */
    public int finalMaxHeight(int[][] positions) {
        List<Integer> history = fallingSquares(positions);
        return history.isEmpty() ? 0 : history.get(history.size() - 1);
    }

    public static void main(String[] args) {
        RangeQuery_P5_FallingSquares solver = new RangeQuery_P5_FallingSquares();
        int[][] squares = {{1, 2}, {2, 3}, {6, 1}};
        int[][] edgeTouch = {{100, 100}, {200, 100}};
        System.out.println("Lazy SegTree: " + solver.fallingSquares(squares));
        System.out.println("Linear Overlap: " + solver.fallingSquaresLinear(squares));
        System.out.println("TreeMap Contour: " + solver.fallingSquaresTreeMap(squares));
        System.out.println("Edge Touch Final Height: " + solver.finalMaxHeight(edgeTouch));
    }
}
