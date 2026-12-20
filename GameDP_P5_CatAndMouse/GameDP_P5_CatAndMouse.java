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
                    // Mouse immediately adopts any winning child; otherwise loses once all options lose
                    if (winner == MOUSE_WIN || --degree[prevM][c][MOUSE_TURN] == 0) {
                        result[prevM][c][MOUSE_TURN] = winner;
                        queue.offer(new int[]{prevM, c, MOUSE_TURN, winner});
                    }
                }
            } else {
                for (int prevC : graph[c]) {
                    // Cat can never legally occupy hole node 0, so ignore parent states with prevC == 0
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

    /**
     * Approach 2: Explicit Predecessor Helper Refactor for Modular Readability.
     */
    private List<int[]> getParents(int[][] graph, int m, int c, int turn) {
        List<int[]> parents = new ArrayList<>();
        if (turn == CAT_TURN) {
            for (int pm : graph[m]) parents.add(new int[]{pm, c, MOUSE_TURN});
        } else {
            for (int pc : graph[c]) {
                if (pc != 0) parents.add(new int[]{m, pc, CAT_TURN});
            }
        }
        return parents;
    }

    public int[][][] solveAllGameStates(int[][] graph) {
        int n = graph.length;
        int[][][] color = new int[n][n][2];
        int[][][] out = new int[n][n][2];
        for (int m = 0; m < n; m++) {
            for (int c = 1; c < n; c++) {
                out[m][c][MOUSE_TURN] = graph[m].length;
                out[m][c][CAT_TURN] = graph[c].length;
                for (int nei : graph[c]) if (nei == 0) out[m][c][CAT_TURN]--;
            }
        }

        Deque<int[]> q = new ArrayDeque<>();
        for (int i = 1; i < n; i++) {
            for (int t = 0; t < 2; t++) {
                color[0][i][t] = MOUSE_WIN;
                q.offer(new int[]{0, i, t, MOUSE_WIN});
                color[i][i][t] = CAT_WIN;
                q.offer(new int[]{i, i, t, CAT_WIN});
            }
        }

        while (!q.isEmpty()) {
            int[] cur = q.poll();
            int m = cur[0], c = cur[1], turn = cur[2], w = cur[3];
            for (int[] par : getParents(graph, m, c, turn)) {
                int pm = par[0], pc = par[1], pt = par[2];
                if (color[pm][pc][pt] != DRAW) continue;
                int expectedWinner = (pt == MOUSE_TURN) ? MOUSE_WIN : CAT_WIN;
                if (w == expectedWinner || --out[pm][pc][pt] == 0) {
                    color[pm][pc][pt] = w;
                    q.offer(new int[]{pm, pc, pt, w});
                }
            }
        }
        return color;
    }

    /**
     * Helper: Count how many non-terminal (m, c) states at Mouse's turn result in a Draw.
     */
    public int countMouseTurnDraws(int[][] graph) {
        int[][][] states = solveAllGameStates(graph);
        int n = graph.length;
        int draws = 0;
        for (int m = 1; m < n; m++) {
            for (int c = 1; c < n; c++) {
                if (states[m][c][MOUSE_TURN] == DRAW) draws++;
            }
        }
        return draws;
    }

    /**
     * Helper: Query exact outcome for any custom starting (mousePos, catPos) pair.
     */
    public int outcomeFromPositions(int[][] graph, int mousePos, int catPos) {
        int[][][] states = solveAllGameStates(graph);
        return states[mousePos][catPos][MOUSE_TURN];
    }

    public static void main(String[] args) {
        GameDP_P5_CatAndMouse solver = new GameDP_P5_CatAndMouse();
        int[][] drawGraph = {
            {2, 5}, {3}, {0, 4, 5}, {1, 4, 5}, {2, 3}, {0, 2, 3}
        };
        int[][] catWinGraph = {
            {1, 3}, {0}, {3}, {0, 2}
        };
        System.out.println("Draw Graph Outcome: " + solver.catMouseGame(drawGraph));
        System.out.println("Cat Win Graph Outcome: " + solver.catMouseGame(catWinGraph));
        System.out.println("Mouse-Turn Draw States: " + solver.countMouseTurnDraws(drawGraph));
        System.out.println("Outcome from (3, 2): " + solver.outcomeFromPositions(drawGraph, 3, 2));
    }
}
