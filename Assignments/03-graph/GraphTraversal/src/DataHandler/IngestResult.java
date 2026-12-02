package DataHandler;

import java.util.LinkedList;

import Graph.Graph;
import Graph.Path;

public record IngestResult(Graph graph, LinkedList<Path> paths) {
}
