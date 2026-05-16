import java.util.*;

public class BreadthFirstSearch<V> extends Search<V> {

    private Map<Vertex<V>, Vertex<V>> edgeTo;
    private Set<Vertex<V>> marked;

    public BreadthFirstSearch(WeightedGraph<V> graph,
                              Vertex<V> source) {

        super(graph, source);

        edgeTo = new HashMap<>();
        marked = new HashSet<>();

        bfs(source);
    }

    private void bfs(Vertex<V> source) {

        Queue<Vertex<V>> queue = new LinkedList<>();

        marked.add(source);
        queue.add(source);

        while (!queue.isEmpty()) {

            Vertex<V> current = queue.poll();

            for (Vertex<V> neighbor :
                    current.getAdjacentVertices().keySet()) {

                if (!marked.contains(neighbor)) {

                    marked.add(neighbor);
                    edgeTo.put(neighbor, current);

                    queue.add(neighbor);
                }
            }
        }
    }

    @Override
    public List<Vertex<V>> pathTo(Vertex<V> destination) {

        List<Vertex<V>> path = new ArrayList<>();

        if (!marked.contains(destination)) {
            return path;
        }

        for (Vertex<V> x = destination;
             x != null;
             x = edgeTo.get(x)) {

            path.add(x);

            if (x.equals(source)) {
                break;
            }
        }

        Collections.reverse(path);

        return path;
    }
}