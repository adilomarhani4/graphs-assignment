// DijkstraSearch.java
import java.util.*;

public class DijkstraSearch<V> extends Search<V> {

    private Map<Vertex<V>, Double> distances;
    private Map<Vertex<V>, Vertex<V>> previous;

    public DijkstraSearch(WeightedGraph<V> graph,
                          Vertex<V> source) {

        super(graph, source);

        distances = new HashMap<>();
        previous = new HashMap<>();

        dijkstra(source);
    }

    private void dijkstra(Vertex<V> source) {

        PriorityQueue<Vertex<V>> pq =
                new PriorityQueue<>(
                        Comparator.comparingDouble(distances::get)
                );

        for (Vertex<V> vertex : graph.getVertices()) {
            distances.put(vertex, Double.MAX_VALUE);
        }

        distances.put(source, 0.0);

        pq.add(source);

        while (!pq.isEmpty()) {

            Vertex<V> current = pq.poll();

            for (Map.Entry<Vertex<V>, Double> entry :
                    current.getAdjacentVertices().entrySet()) {

                Vertex<V> neighbor = entry.getKey();
                double weight = entry.getValue();

                double newDistance =
                        distances.get(current) + weight;

                if (newDistance < distances.get(neighbor)) {

                    distances.put(neighbor, newDistance);

                    previous.put(neighbor, current);

                    pq.add(neighbor);
                }
            }
        }
    }

    @Override
    public List<Vertex<V>> pathTo(Vertex<V> destination) {

        List<Vertex<V>> path = new ArrayList<>();

        if (!distances.containsKey(destination)) {
            return path;
        }

        for (Vertex<V> at = destination;
             at != null;
             at = previous.get(at)) {

            path.add(at);

            if (at.equals(source)) {
                break;
            }
        }

        Collections.reverse(path);

        return path;
    }

    public double distanceTo(Vertex<V> destination) {
        return distances.get(destination);
    }
}