import DataHandler.IngestResult;
import DataHandler.Ingester;

public class App {
    public static void main(String[] args) throws Exception {
        IngestResult res = Ingester.ingest("data/map.dat");

        res.graph().printGraph();
    }
}
