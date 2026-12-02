package Graph;

public class Path {
  Node start;
  Node end;
  Algorithm algo;

  public Path(Node start, Node end, Algorithm algo) {
    this.start = start;
    this.end = end;
    this.algo = algo;
  }

  @Override
  public String toString() {
    return "Path from " + start + " to " + end + " using " + algo;
  }
}
