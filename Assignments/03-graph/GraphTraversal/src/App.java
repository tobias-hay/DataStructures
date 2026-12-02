import DataHandler.IngestResult;
import DataHandler.Ingester;
import Graph.Path;

public class App {
    public static void main(String[] args) throws Exception {
        IngestResult res = Ingester.ingest("data/map.dat");

        res.graph().printGraph();
        for (Path p : res.paths()) {
            System.out.println(p);
        }
    }
}
