package Data_structures.Graph;

public class Graph_1 {
	private int V; // number of vertices in the graph
	private int E; // number of edges in the graph
	private int[][] adjMatric;

	public Graph_1(int node) {
		this.V = node;
		this.E = 0;
		this.adjMatric = new int[node][node];
	}

	public void addEdge(int u, int v) {
		adjMatric[u][v] = 1;
		adjMatric[v][u] = 1;
		E++;
	}

	public String toString() {
		StringBuilder sb = new StringBuilder();
		sb.append(V + " vertices, " + E + " edges" + "\n");
		for (int v = 0; v < V; v++) {
			sb.append(v + ": ");
			for (int w : adjMatric[v]) {
				sb.append(w + " ");
			}
			sb.append("\n");
		}
		return sb.toString();

	}

	public static void main(String[] args) {
		Graph_1 graph = new Graph_1(4);
		graph.addEdge(0, 1);
		graph.addEdge(1, 2);
		graph.addEdge(2, 3);
		graph.addEdge(3, 0);
		System.out.println(graph);
	}
}
