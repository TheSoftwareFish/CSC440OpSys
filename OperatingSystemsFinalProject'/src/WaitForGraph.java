import java.util.*;

public class WaitForGraph {
    private final int V;
    private final List<List<Integer>> adj;

    public WaitForGraph(int V) {
        this.V = V;
        adj = new ArrayList<>(V);
        for (int i = 0; i < V; i++) adj.add(new LinkedList<>());
    }

    public void addEdge(int v, int w) {
        adj.get(v).add(w);
    }

    private boolean isCyclicUtil(int i, boolean[] visited, boolean[] recStack) {
        if (recStack[i]) return true;
        if (visited[i]) return false;
        visited[i] = true;
        recStack[i] = true;
        for (Integer neighbor : adj.get(i)) {
            if (isCyclicUtil(neighbor, visited, recStack)) return true;
        }
        recStack[i] = false;
        return false;
    }

    public boolean detectDeadlock() {
        boolean[] visited = new boolean[V];
        boolean[] recStack = new boolean[V];
        for (int i = 0; i < V; i++) {
            if (isCyclicUtil(i, visited, recStack)) return true;
        }
        return false;
    }
}
