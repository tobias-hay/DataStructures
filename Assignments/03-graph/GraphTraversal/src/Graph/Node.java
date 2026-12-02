package Graph;

import java.util.LinkedList;

public class Node {
  public String name;
  public int id;
  public LinkedList<Edge> edges; // Outgoing edges

  // PRIMS
  public boolean visited;

  // DIJKSTRA
  public int dist;
  public Node prev;

  // A*
  public float x;
  public float y;
  public int h; // heuristic
  public int f; // dist + h

  public Node(int id, String name, float x, float y) {
    this.id = id;
    this.name = name;
    this.edges = new LinkedList<>();

    // PRIMS
    this.visited = false;

    // DIJKSTRA
    this.dist = 0;
    this.prev = null;

    // A*
    this.x = x;
    this.y = y;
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
