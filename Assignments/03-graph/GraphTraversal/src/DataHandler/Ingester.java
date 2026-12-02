package DataHandler;

import java.nio.file.Files;
import java.util.LinkedList;
import java.util.List;

import Graph.Graph;
import Graph.Node;
import Graph.Path;

public class Ingester {
  public static IngestResult ingest(String filePath) {
    Graph graph = new Graph();
    LinkedList<Path> paths = new LinkedList<>();

    try {
      List<String> lines = Files.readAllLines(java.nio.file.Path.of("src/" + filePath));

      handleNodes(graph, lines);
    } catch (Exception e) {
      System.err.println("Error reading file: " + e.getMessage());
      e.printStackTrace();
    }

    return new IngestResult(graph, paths);
  }

  private static void handleNodes(Graph graph, List<String> lines) {
    String rawNodeLineCount = lines.removeFirst();
    int nodeLineCount = Integer.parseInt(rawNodeLineCount);

    for (int i = 0; i < nodeLineCount; i++) {
      String rawNodeString = lines.removeFirst();
      String[] nodeParts = rawNodeString.split(",");

      if (nodeParts.length != 5) {
        throw new IllegalArgumentException("Invalid node line format: " + rawNodeString);
      }

      int id;
      float x;
      float y;
      String description = nodeParts[4];

      try {
        id = Integer.parseInt(nodeParts[0]);
        x = Float.parseFloat(nodeParts[1]);
        y = Float.parseFloat(nodeParts[2]);
      } catch (NumberFormatException e) {
        throw new IllegalArgumentException("Invalid number format in node line: " + rawNodeString, e);
      }

      graph.addNode(new Node(id, description, x, y));
    }
  }
}
