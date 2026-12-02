package Graph;

public class Path {
  public Node start;
  public Node end;
  public Algorithm algo;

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
