package Graph;

import java.util.LinkedList;

public class Node {
  public String name;
  public LinkedList<Edge> edges; // Outgoing edges

  // PRIMS
  public boolean visited;

  // DIJKSTRA
  public int dist;
  public Node prev;

  // A*
  public int x;
  public int y;
  public int h; // heuristic
  public int f; // dist + h

  public Node(String name) {
    this.name = name;
    this.edges = new LinkedList<>();

    // PRIMS
    this.visited = false;

    // DIJKSTRA
    this.dist = 0;
    this.prev = null;

    // A*
    this.x = 0;
    this.y = 0;
    this.h = 0;
    this.f = 0;
  }

  public void visit() {
    this.visited = true;
  }

  @Override
  public String toString() {
    return name;
  }
}
