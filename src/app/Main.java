package app;

public class Main {
    public static void main(String[] args) {
        Graph g = new Graph(false);

        g.addVertex(1);
        g.addVertex(2);
        g.addVertex(3);
        g.addVertex(4);
        g.addVertex(5);

        g.addEdge(1, 2);
        g.addEdge(1, 3);
        g.addEdge(2, 4);
        g.addEdge(3, 5);
        g.addEdge(2, 5); // one more edge

        System.out.println("Initial graph:");
        System.out.println(g);

        System.out.println("\nChecks:");
        System.out.println("hasVertex(3): " + g.hasVertex(3));
        System.out.println("hasVertex(99): " + g.hasVertex(99));

        System.out.println("hasEdge(2,4): " + g.hasEdge(2, 4));
        System.out.println("hasEdge(4,2): " + g.hasEdge(4, 2)); // true for undirected

        g.removeEdge(1, 3);
        System.out.println("\nAfter removeEdge(1,3):");
        System.out.println("hasEdge(1,3): " + g.hasEdge(1, 3));
        System.out.println("Graph now:\n" + g);

        g.removeVertex(4);
        System.out.println("\nAfter removeVertex(4):");
        System.out.println("hasVertex(4): " + g.hasVertex(4));
        System.out.println("hasEdge(2,4): " + g.hasEdge(2, 4));
        System.out.println("Graph now:\n" + g);
    }
}