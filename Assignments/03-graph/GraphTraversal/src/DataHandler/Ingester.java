package DataHandler;

import java.nio.file.Files;
import java.util.LinkedList;
import java.util.List;

import Graph.Algorithm;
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
      handleEdges(graph, lines);
      handlePaths(graph, paths, lines);
    } catch (Exception e) { // In case of an error reading the file
      System.err.println("Error reading file: " + e.getMessage());
      e.printStackTrace();
    }

    // returns result as a 'record' of two objects for easier processing in the main
    // file
    return new IngestResult(graph, paths);
  }

  /**
   * Import the node data from the file provided
   * 
   * @param graph the graph object the nodes get added too
   * @param lines the rest of the lines in the file
   */
  private static void handleNodes(Graph graph, List<String> lines) {
    String rawNodeLineCount = lines.removeFirst(); // remove first so it is no longer considered in next steps
    int nodeLineCount = Integer.parseInt(rawNodeLineCount);

    // Loop over the number of lines the data file claims to have on node data,
    // removing each one
    for (int i = 0; i < nodeLineCount; i++) {
      String rawNodeString = lines.removeFirst();
      String[] nodeParts = rawNodeString.split(",");

      // Makes sure that the data line contains the number of expected parts
      if (nodeParts.length != 5) {
        throw new IllegalArgumentException("Invalid node line format: " + rawNodeString);
      }

      // init the data vars
      int id;
      double x;
      double y;
      String description = nodeParts[4];

      // parse the data from the line
      try {
        id = Integer.parseInt(nodeParts[0]);
        x = Double.parseDouble(nodeParts[1]);
        y = Double.parseDouble(nodeParts[2]);
      } catch (NumberFormatException e) {
        throw new IllegalArgumentException("Invalid number format in node line: " + rawNodeString, e);
      }

      // creates a new node and adds it to the graph
      graph.addNode(new Node(id, description, x, y));
    }
  }

  /**
   * Import the edge data from the file provided
   * 
   * @param graph the graph object the edges get added too
   * @param lines the rest of the lines in the file
   */
  private static void handleEdges(Graph graph, List<String> lines) {
    String rawEdgeLineCount = lines.removeFirst();
    int edgeLineCount = Integer.parseInt(rawEdgeLineCount);

    // Loop over the number of lines the data file claims to have on edge data,
    // removing each one
    for (int i = 0; i < edgeLineCount; i++) {
      String rawEdgeString = lines.removeFirst();
      String[] edgeParts = rawEdgeString.split(" ");

      // makes sure the data line contains the number of expected parts
      if (edgeParts.length != 3) {
        throw new IllegalArgumentException("Invalid edge line format: " + rawEdgeString);
      }

      // init the data vars
      int stNodeId;
      int enNodeId;
      int biDirectional;

      // attempt to parse the data from the line, throwing an error if it fails
      try {
        stNodeId = Integer.parseInt(edgeParts[0]);
        enNodeId = Integer.parseInt(edgeParts[1]);
        biDirectional = Integer.parseInt(edgeParts[2]);
      } catch (NumberFormatException e) {
        throw new IllegalArgumentException("Invalid number format in edge line: " + rawEdgeString, e);
      }

      // grab the references to the nodes in the graph by the ID field
      Node stNode = graph.getNodeById(stNodeId);
      Node enNode = graph.getNodeById(enNodeId);

      // add the edge to the graph
      graph.addEdge(stNode, enNode, Graph.haversineDist(stNode.loc, enNode.loc));
      if (biDirectional == 2) { // if it is bi-directional, add the reverse edge as well
        graph.addEdge(enNode, stNode, Graph.haversineDist(enNode.loc, stNode.loc));
      }
    }
  }

  /**
   * Import the path data from the file provided
   * 
   * @param graph the graph object so we can identify the node IDs
   * @param paths the list of paths to add to
   * @param lines the rest of the lines in the file
   */
  private static void handlePaths(Graph graph, LinkedList<Path> paths, List<String> lines) {
    String rawPathLineCount = lines.removeFirst();
    int pathLineCount = Integer.parseInt(rawPathLineCount);

    // Loop over the number of lines the data file claims to have on path data,
    // removing each one
    for (int i = 0; i < pathLineCount; i++) {
      String rawPathString = lines.removeFirst();
      String[] pathParts = rawPathString.split(" ");

      // checks that the data line contains the number of expected parts
      if (pathParts.length != 2) {
        throw new IllegalArgumentException("Invalid path line format: " + rawPathString);
      }

      // init the data vars
      int stNodeId;
      int enNodeId;

      // parse data from the file
      try {
        stNodeId = Integer.parseInt(pathParts[0]);
        enNodeId = Integer.parseInt(pathParts[1]);
      } catch (NumberFormatException e) {
        throw new IllegalArgumentException("Invalid number format in path line: " + rawPathString, e);
      }

      // get the nodes from the graph based on ID
      Node stNode = graph.getNodeById(stNodeId);
      Node enNode = graph.getNodeById(enNodeId);

      // add an a_star and dijkstra traversal of each path to the list of paths
      paths.add(new Path(stNode, enNode, Algorithm.DIJKSTRA));
      paths.add(new Path(stNode, enNode, Algorithm.A_STAR));
    }
  }
}
