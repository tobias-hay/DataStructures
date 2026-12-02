package Graph;

import java.util.LinkedList;

public class Node {
  public record Point(double x, double y) {
    @Override
    public String toString() {
      return "(" + x + ", " + y + ")";
    }
  };

  public String name;
  public int id;
  public LinkedList<Edge> edges; // Outgoing edges

  // PRIMS
  public boolean visited;

  // DIJKSTRA
  public double dist;
  public Node prev;

  // A*
  public Point loc;
  public double h; // heuristic
  public double f; // dist + h

  public Node(int id, String name, double x, double y) {
    this.id = id;
    this.name = name;
    this.edges = new LinkedList<>();

    // PRIMS
    this.visited = false;

    // DIJKSTRA
    this.dist = 0;
    this.prev = null;

    // A*
    this.loc = new Point(x, y);
    this.h = 0;
    this.f = 0;
  }

  public void visit() {
    this.visited = true;
  }

  @Override
  public String toString() {
    return name + " (" + id + ")";
  }
}
