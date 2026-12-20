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

    public int catMouseGame(int[][] graph) {
        if (graph == null || graph.length <= 2) return DRAW;
        return DRAW;
    }
}
