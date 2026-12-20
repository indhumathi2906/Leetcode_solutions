package GameDP_P5_CatAndMouse;

import java.util.*;

/**
 * LeetCode 913: Cat and Mouse
 * Retrograde game theory on an undirected graph:
 * Mouse starts at 1, Cat starts at 2, Hole is at 0 (Cat cannot enter 0).
 * Return 1 (Mouse wins), 2 (Cat wins), or 0 (Draw).
 */
public class GameDP_P5_CatAndMouse {

    private static final int DRAW = 0;
    private static final int MOUSE_WIN = 1;
    private static final int CAT_WIN = 2;
    private static final int MOUSE_TURN = 0;
    private static final int CAT_TURN = 1;

    /**
     * Approach 1: Retrograde Topological BFS Over Game States (mouse, cat, turn).
     * Initializes known terminal states and propagates wins backward using child out-degrees.
     * States never reached remain DRAW (0).
     * Time Complexity: O(N^3), Space Complexity: O(N^2).
     */
    public int catMouseGame(int[][] graph) {
        if (graph == null || graph.length <= 2) return DRAW;
        int n = graph.length;
        int[][][] result = new int[n][n][2];
        int[][][] degree = new int[n][n][2];

        for (int m = 0; m < n; m++) {
            for (int c = 1; c < n; c++) {
                degree[m][c][MOUSE_TURN] = graph[m].length;
                degree[m][c][CAT_TURN] = graph[c].length;
                for (int next : graph[c]) {
                    if (next == 0) {
                        degree[m][c][CAT_TURN]--;
                        break;
                    }
                }
            }
        }

        Deque<int[]> queue = new ArrayDeque<>();
        for (int i = 1; i < n; i++) {
            result[0][i][MOUSE_TURN] = MOUSE_WIN;
            result[0][i][CAT_TURN] = MOUSE_WIN;
            queue.offer(new int[]{0, i, MOUSE_TURN, MOUSE_WIN});
            queue.offer(new int[]{0, i, CAT_TURN, MOUSE_WIN});

            result[i][i][MOUSE_TURN] = CAT_WIN;
            result[i][i][CAT_TURN] = CAT_WIN;
            queue.offer(new int[]{i, i, MOUSE_TURN, CAT_WIN});
            queue.offer(new int[]{i, i, CAT_TURN, CAT_WIN});
        }

        while (!queue.isEmpty()) {
            int[] state = queue.poll();
            int m = state[0], c = state[1], turn = state[2], winner = state[3];
            int prevTurn = 1 - turn;

            if (prevTurn == MOUSE_TURN) {
                for (int prevM : graph[m]) {
                    if (result[prevM][c][MOUSE_TURN] != DRAW) continue;
                    if (winner == MOUSE_WIN || --degree[prevM][c][MOUSE_TURN] == 0) {
                        result[prevM][c][MOUSE_TURN] = winner;
                        queue.offer(new int[]{prevM, c, MOUSE_TURN, winner});
                    }
                }
            } else {
                for (int prevC : graph[c]) {
                    if (prevC == 0 || result[m][prevC][CAT_TURN] != DRAW) continue;
                    if (winner == CAT_WIN || --degree[m][prevC][CAT_TURN] == 0) {
                        result[m][prevC][CAT_TURN] = winner;
                        queue.offer(new int[]{m, prevC, CAT_TURN, winner});
                    }
                }
            }
        }
        return result[1][2][MOUSE_TURN];
    }
}
