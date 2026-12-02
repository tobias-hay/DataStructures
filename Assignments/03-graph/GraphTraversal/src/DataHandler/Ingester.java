package DataHandler;

import java.nio.file.Files;
import java.util.LinkedList;
import java.util.List;

import Graph.Algorithm;
import Graph.Graph;
import Graph.Node;
import Graph.Path;
import Graph.Node.Point;

public class Ingester {
  public static IngestResult ingest(String filePath) {
    Graph graph = new Graph();
    LinkedList<Path> paths = new LinkedList<>();

    try {
      List<String> lines = Files.readAllLines(java.nio.file.Path.of("src/" + filePath));

      handleNodes(graph, lines);
      handleEdges(graph, lines);
      handlePaths(graph, paths, lines);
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
      double x;
      double y;
      String description = nodeParts[4];

      try {
        id = Integer.parseInt(nodeParts[0]);
        x = Double.parseDouble(nodeParts[1]);
        y = Double.parseDouble(nodeParts[2]);
      } catch (NumberFormatException e) {
        throw new IllegalArgumentException("Invalid number format in node line: " + rawNodeString, e);
      }

      graph.addNode(new Node(id, description, x, y));
    }
  }

  private static void handlePaths(Graph graph, LinkedList<Path> paths, List<String> lines) {
    String rawPathLineCount = lines.removeFirst();
    int pathLineCount = Integer.parseInt(rawPathLineCount);

    for (int i = 0; i < pathLineCount; i++) {
      String rawPathString = lines.removeFirst();
      String[] pathParts = rawPathString.split(" ");

      if (pathParts.length != 2) {
        throw new IllegalArgumentException("Invalid path line format: " + rawPathString);
      }

      int stNodeId;
      int enNodeId;

      try {
        stNodeId = Integer.parseInt(pathParts[0]);
        enNodeId = Integer.parseInt(pathParts[1]);
      } catch (NumberFormatException e) {
        throw new IllegalArgumentException("Invalid number format in path line: " + rawPathString, e);
      }

      Node stNode = graph.getNodeById(stNodeId);
      Node enNode = graph.getNodeById(enNodeId);

      paths.add(new Path(stNode, enNode, Algorithm.DIJKSTRA));
    }
  }

  private static void handleEdges(Graph graph, List<String> lines) {
    String rawEdgeLineCount = lines.removeFirst();
    int edgeLineCount = Integer.parseInt(rawEdgeLineCount);

    for (int i = 0; i < edgeLineCount; i++) {
      String rawEdgeString = lines.removeFirst();
      String[] edgeParts = rawEdgeString.split(" ");

      if (edgeParts.length != 3) {
        throw new IllegalArgumentException("Invalid edge line format: " + rawEdgeString);
      }

      int stNodeId;
      int enNodeId;
      int biDirectional;

      try {
        stNodeId = Integer.parseInt(edgeParts[0]);
        enNodeId = Integer.parseInt(edgeParts[1]);
        biDirectional = Integer.parseInt(edgeParts[2]);
      } catch (NumberFormatException e) {
        throw new IllegalArgumentException("Invalid number format in edge line: " + rawEdgeString, e);
      }

      Node stNode = graph.getNodeById(stNodeId);
      Node enNode = graph.getNodeById(enNodeId);

      graph.addEdge(stNode, enNode, haversineDist(stNode.loc, enNode.loc));
      if (biDirectional == 2) {
        graph.addEdge(enNode, stNode, haversineDist(enNode.loc, stNode.loc));
      }
    }
  }

  // Algo curtesy of
  // https://www.geeksforgeeks.org/dsa/haversine-formula-to-find-distance-between-two-points-on-a-sphere/
  private static double haversineDist(Point stPoint, Point enPoint) {
    double dLat = Math.toRadians(enPoint.x() - stPoint.x());
    double dLon = Math.toRadians(enPoint.y() - stPoint.y());

    double stLatRad = Math.toRadians(stPoint.x());
    double enLatRad = Math.toRadians(enPoint.x());

    double a = Math.pow(Math.sin(dLat / 2), 2) +
        Math.pow(Math.sin(dLon / 2), 2) *
            Math.cos(stLatRad) *
            Math.cos(enLatRad);

    double rad = 6371; // rad of earth in km
    double c = 2 * Math.asin(Math.sqrt(a));

    return rad * c;
  }
}
