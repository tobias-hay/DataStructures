import java.util.LinkedList;

import DataHandler.IngestResult;
import DataHandler.Ingester;
import Graph.Algorithm;
import Graph.Graph;
import Graph.Path;

public class App {
    public static void main(String[] args) throws Exception {
        IngestResult res = Ingester.ingest("data/map.dat");

        // get the data from the ingester
        Graph graph = res.graph();
        LinkedList<Path> paths = res.paths();

        // loop over the paths and execute the algos on them
        for (Path p : paths) {
            if (p.algo == Algorithm.DIJKSTRA) {
                graph.dijkstra(p.start, p.end);
            } else if (p.algo == Algorithm.A_STAR) {
                graph.aStar(p.start, p.end);
            } else {
                System.err.println("Unknown algorithm: " + p.algo);
            }

            System.out.println("-------------");
        }
    }
}
