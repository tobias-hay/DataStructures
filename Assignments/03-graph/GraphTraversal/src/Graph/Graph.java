package Graph;

import java.util.LinkedList;
import java.util.Stack;

import Graph.Node.Point;

public class Graph {
  private final boolean DEBUG = false;

  // All the nodes
  private LinkedList<Node> nodes;

  public Graph() {
    this.nodes = new LinkedList<>();
  }

  public boolean addNode(Node node) {
    return nodes.add(node);
  }

  public boolean addEdge(Node start, Node end, double weight) {
    return start.edges.add(new Edge(start, end, weight));
  }

  public Node getNodeById(int id) {
    for (Node node : nodes) {
      if (node.id == id) {
        return node;
      }
    }

    return null;
  }

  /**
   * Mark all nodes in the graph as having not been visited yet.
   */
  private void resetAllNodeVisitState() {
    for (Node node : nodes) {
      node.visited = false;
    }
  }

  private void resetAllNodeDistData() {
    for (Node node : nodes) {
      node.dist = Integer.MAX_VALUE;
    }
  }

  private void resetAllNodePrevData() {
    for (Node node : nodes) {
      node.prev = null;
    }
  }

  private void resetAStarProps() {
    for (Node n : nodes) {
      n.f = Integer.MAX_VALUE;
      n.h = 0;
      n.dist = 0;
    }
  }

  /**
   * Util to check if you have visited all nodes in the graph
   */
  private boolean allNodesVisited() {
    for (Node node : nodes) {
      if (!node.visited)
        return false;
    }

    return true;
  }

  private Edge findSmallestEdge() {
    double min = Integer.MAX_VALUE;
    Edge candidate = null;

    for (Node node : nodes) {
      if (node.visited) {
        for (Edge edge : node.edges) {
          if (edge.weight < min && !edge.end.visited) {
            min = edge.weight;
            candidate = edge;
          }
        } // end for edge
      } // end node if
    } // end for node

    return candidate;
  }

  /**
   * Returns node with smallest dist that is not visited
   * 
   * @return Node or null
   */
  private Node findSmallestNode() {
    double min = Integer.MAX_VALUE;
    Node cNode = null;

    for (Node node : nodes) {
      if (!node.visited) {
        if (node.dist < min) {
          min = node.dist;
          cNode = node;
        }
      }
    }

    return cNode;
  }

  private Node findSmallestFNode(LinkedList<Node> list) {
    Node caNode = null;
    double min = Integer.MAX_VALUE;

    for (Node n : list) {
      if (n.f < min) {
        caNode = n;
        min = n.f;
      }
    }

    return caNode;
  }

  private void printDijkstraTable() {
    System.out.println();

    System.out.printf("%-10s%-10s%-15s%-10s\n", "NAME", "VISITED", "DIST", "PREV");

    for (Node node : nodes) {
      System.out.printf("%-10s%-10s%-15s%-10s\n", node.name, node.visited, node.dist, node.prev);
    }

    System.out.println();
  }

  private void printAStarTable() {
    System.out.println();

    System.out.printf("%-15s%-15s%-15s%-15s%-15s\n", "NAME", "G", "H", "F", "PREV");

    for (Node node : nodes) {
      System.out.printf("%-15s%-15s%-15s%-15s%-15s\n", node.name, node.dist, node.h, node.f, node.prev);
    }

    System.out.println();
  }

  // Algo curtesy of
  // https://www.geeksforgeeks.org/dsa/haversine-formula-to-find-distance-between-two-points-on-a-sphere/
  public static double haversineDist(Point stPoint, Point enPoint) {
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

  /**
   * Print out the MST of the graph using Prim's algo
   * 
   * Graph must already be constructed by the caller.
   */
  public void prims() {
    int mst_weight = 0;

    if (DEBUG)
      System.out.println("PRIM");

    // Mark all nodes as un-visited
    resetAllNodeVisitState();

    // Identify a starting node
    Node tmp = nodes.getFirst();
    if (DEBUG)
      System.out.println("Starting at node: " + tmp);

    tmp.visit();
    if (DEBUG)
      System.out.println(tmp + " marked as visited");

    // Continue until all nodes are visited
    if (DEBUG)
      System.out.println("Visit all nodes");

    while (!allNodesVisited()) {
      // Find smallest edge
      Edge smallestEdge = findSmallestEdge();
      if (DEBUG)
        System.out.println("Smallest edge: " + smallestEdge);

      // Add cost to total
      mst_weight += smallestEdge.weight;

      // Mark dest as visited
      smallestEdge.end.visit();
    }

    // Report final weight
    System.out.println("Total MST cost is " + mst_weight);
  }

  /**
   * Dijkstra Algo
   * 
   * Find the guaranteed shortest path from start to end
   */
  public void dijkstra(Node start, Node end) {
    // Reset all Dijkstra properties
    resetAllNodeVisitState();
    resetAllNodeDistData();
    resetAllNodePrevData();

    Node curr = start;
    curr.dist = 0;

    while (curr != null) {
      if (DEBUG)
        System.out.println("Current node: " + curr + ", dist: " + curr.dist);

      // Found end, no more processing needed
      if (curr == end) {
        break;
      }

      for (Edge edge : curr.edges) {
        if (DEBUG)
          System.out.println("\tEdge: " + edge + ", visited: " + edge.end.visited);

        if (!edge.end.visited) {
          double newDist = curr.dist + edge.weight;
          if (DEBUG)
            System.out.println("\t\tNew Dist: " + newDist + " (" + curr.dist + " + " + edge.weight + ")");

          if (newDist < edge.end.dist) {
            edge.end.dist = newDist;
            edge.end.prev = curr;
            if (DEBUG)
              System.out.println("\t\tUpdated dist for " + edge.end + " to " + edge.end.dist);
          } // end dist if
        } // end visit if
      } // end ege for

      curr.visit();

      if (DEBUG)
        printDijkstraTable();

      curr = findSmallestNode();
    }

    Stack<Node> path = new Stack<>();
    curr = end;

    while (curr != null) {
      path.push(curr);
      curr = curr.prev;
    }

    System.out.println("Shortest path from " + start + " to " + end);

    while (!path.isEmpty()) {
      System.out.println("Go to " + path.pop());
    }
  }

  /**
   * 
   */
  public void aStar(Node start, Node end) {
    // Reset all A* properties
    resetAllNodeVisitState();
    resetAllNodeDistData();
    resetAllNodePrevData();
    resetAStarProps();

    LinkedList<Node> open = new LinkedList<>();
    LinkedList<Node> closed = new LinkedList<>();
    Node curr = start;
    curr.h = haversineDist(curr.loc, end.loc);
    curr.f = curr.dist + curr.h;

    boolean foundEnd = false;
    while (!foundEnd) {
      if (DEBUG)
        System.out.println("Current Node: " + curr);

      // Process all outgoing nodes
      for (Edge edge : curr.edges) {
        if (DEBUG)
          System.out.println("\tChecking edge: " + edge);

        // tmp for legibility
        Node dest = edge.end;

        // If dest is not in either list add it to open
        if (!open.contains(dest) && !closed.contains(dest)) {
          if (DEBUG)
            System.out.println("\t\tAdding " + dest + " to open list, not in either");
          open.add(dest);
        }

        double g = curr.dist + edge.weight;
        double h = haversineDist(dest.loc, end.loc);
        double f = g + h;
        if (DEBUG)
          System.out.println("\t\tg=" + g + "; h=" + h + "; f=" + f);
        if (DEBUG)
          System.out.println("\t\tComparing " + dest + " f val of " + dest.f + " to new f of " + f);

        if (f < dest.f) {
          dest.dist = g;
          dest.h = h;
          dest.f = f;
          dest.prev = curr;
          if (DEBUG)
            System.out.println("\t\t\tSmaller f found, updating " + dest + " g=" + g + "; h=" + h + "; f=" + f);
        }

        if (dest == end) {
          foundEnd = true;
          break;
        }
      } // end of for edge

      if (DEBUG)
        printAStarTable();
      if (DEBUG)
        System.out.println("open: " + open + "\nclosed: " + closed);

      closed.add(curr);
      open.remove(curr);
      curr = findSmallestFNode(open);

    } // end of while !found

    Stack<Node> path = new Stack<>();
    curr = end;

    while (curr != null) {
      path.push(curr);
      curr = curr.prev;
    }

    System.out.println("A* path from " + start + " to " + end);

    while (!path.isEmpty()) {
      System.out.println("Go to " + path.pop());
    }
  }

  public void printGraph() {
    for (Node node : nodes) {
      for (Edge edge : node.edges) {
        System.out.print(edge);
      }

      System.out.print("\n");
    }
  }
}
