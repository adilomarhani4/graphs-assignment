public class Main {

    public static void main(String[] args) {

        WeightedGraph<String> graph =
                new WeightedGraph<>();

        Vertex<String> a = new Vertex<>("A");
        Vertex<String> b = new Vertex<>("B");
        Vertex<String> c = new Vertex<>("C");
        Vertex<String> d = new Vertex<>("D");

        graph.addVertex(a);
        graph.addVertex(b);
        graph.addVertex(c);
        graph.addVertex(d);

        graph.addEdge(a, b, 5);
        graph.addEdge(a, c, 2);
        graph.addEdge(c, b, 1);
        graph.addEdge(b, d, 3);
        graph.addEdge(c, d, 7);

        System.out.println("BFS:");

        BreadthFirstSearch<String> bfs =
                new BreadthFirstSearch<>(graph, a);

        System.out.println(bfs.pathTo(d));

        System.out.println();

        System.out.println("Dijkstra:");

        DijkstraSearch<String> dijkstra =
                new DijkstraSearch<>(graph, a);

        System.out.println(dijkstra.pathTo(d));

        System.out.println(
                "Distance: " +
                        dijkstra.distanceTo(d)
        );
    }
}