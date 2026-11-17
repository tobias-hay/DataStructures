import java.util.HashMap;

import Graph.Graph;
import Graph.Node;

public class App {
    public static void main(String[] args) throws Exception {
        Graph pa = new Graph();

        // for (int i = 0; i < cities.length(); i++) {
        // char city = cities.charAt(i);

        // Node c = new Node(city+""); // make it a string
        // pa.addNode(c);
        // }

        Node w = new Node("W");
        Node e = new Node("E");
        Node o = new Node("O");
        Node a = new Node("A");
        Node p = new Node("P");
        Node h = new Node("H");
        Node i = new Node("I");
        Node j = new Node("J");

        pa.addNode(w);
        pa.addNode(e);
        pa.addNode(o);
        pa.addNode(a);
        pa.addNode(p);
        pa.addNode(h);
        pa.addNode(i);
        pa.addNode(j);

        pa.addEdge(w, o, 21);
        pa.addEdge(w, h, 20);
        pa.addEdge(w, j, 22);
        pa.addEdge(w, e, 40);

        pa.addEdge(e, w, 40);
        pa.addEdge(e, i, 35);

        pa.addEdge(o, w, 21);
        pa.addEdge(o, a, 16);

        pa.addEdge(a, o, 16);
        pa.addEdge(a, p, 18);

        pa.addEdge(p, a, 18);
        pa.addEdge(p, h, 21);

        pa.addEdge(h, w, 20);
        pa.addEdge(h, p, 21);
        pa.addEdge(h, i, 41);

        pa.addEdge(i, e, 35);
        pa.addEdge(i, h, 41);
        pa.addEdge(i, j, 10);

        pa.addEdge(j, w, 22);
        pa.addEdge(j, i, 10);

        pa.printGraph();

        pa.prims();

        // Dijkstra Graph
        Graph graph = new Graph();

        // nodes/vertices
        Node aD = new Node("A");
        Node b = new Node("B");
        Node c = new Node("C");
        Node d = new Node("D");
        Node eD = new Node("E");
        Node f = new Node("F");
        Node g = new Node("G");

        graph.addNode(aD);
        graph.addNode(b);
        graph.addNode(c);
        graph.addNode(d);
        graph.addNode(eD);
        graph.addNode(f);
        graph.addNode(g);

        // edges
        graph.addEdge(aD, b, 2);
        graph.addEdge(aD, c, 3);
        graph.addEdge(aD, d, 3);

        graph.addEdge(b, aD, 2);
        graph.addEdge(b, c, 4);
        graph.addEdge(b, eD, 3);

        graph.addEdge(c, aD, 3);
        graph.addEdge(c, b, 4);
        graph.addEdge(c, eD, 1);
        graph.addEdge(c, d, 5);
        graph.addEdge(c, f, 6);

        graph.addEdge(d, aD, 3);
        graph.addEdge(d, c, 5);
        graph.addEdge(d, f, 7);

        graph.addEdge(eD, b, 3);
        graph.addEdge(eD, c, 1);
        graph.addEdge(eD, f, 8);

        graph.addEdge(f, d, 7);
        graph.addEdge(f, c, 6);
        graph.addEdge(f, eD, 8);
        graph.addEdge(f, g, 9);

        graph.addEdge(g, f, 9);

        graph.printGraph();

        graph.dijkstra(aD, g);

        Graph aStarGraph = new Graph();

        final String ALPHA = "ABCDEFGHIJKLMNOP";
        HashMap<String, Node> nodes = new HashMap<>();

        for (int iter = 0; iter < ALPHA.length(); iter++) {
            String name = ALPHA.charAt(iter) + "";

            String key = name;
            Node value = new Node(name);

            nodes.put(key, value);
            aStarGraph.addNode(value);
        }

        final String[] edges = {
                "AB5",
                "AC5",
                "BC4",
                "BD3",
                "CD7",
                "CH8",
                "CE7",
                "DH11",
                "DK16",
                "DL13",
                "DM14",
                "EH5",
                "EF4",
                "FG9",
                "GN12",
                "HI3",
                "IJ4",
                "JP8",
                "JN3",
                "KN7",
                "KP4",
                "KL5",
                "LO4",
                "LM9",
                "MO5",
                "NP7",
        };

        for (int iter = 0; iter < edges.length; iter++) {
            String origin = edges[iter].charAt(0) + "";
            String destination = edges[iter].charAt(1) + "";
            int weight = Integer.parseInt(edges[iter].substring(2));

            // System.out.println("adding edge- " + origin + " to " + destination + " with
            // weight " + weight);

            aStarGraph.addEdge(nodes.get(origin), nodes.get(destination), weight);
            aStarGraph.addEdge(nodes.get(destination), nodes.get(origin), weight);
        }

        /*
         * ADD HEURISTIC DATA
         */
        final String[] heuristicData = {
                "A,0,8", // node name, x, y
                "B,2,11",
                "C,3,8",
                "D,4,12",
                "E,4,4",
                "F,1,3",
                "G,6,1",
                "H,7,6",
                "I,9,5",
                "J,12,4",
                "K,12,8",
                "L,12,11",
                "M,12,14",
                "N,14,3",
                "O,15,12",
                "P,16,8",
        };
        for (int iter = 0; iter < heuristicData.length; iter++) {
            String[] tokens = heuristicData[iter].split(",");

            Node node = nodes.get(tokens[0]);

            node.x = Integer.parseInt(tokens[1]);
            node.y = Integer.parseInt(tokens[2]);
        }

        aStarGraph.printGraph();
        // graph.saveDotFormat();

        // graph.prim();

        // graph.dijkstra(nodes.get("A"), nodes.get("O"));

        aStarGraph.aStar(nodes.get("A"), nodes.get("P"));
    }
}
