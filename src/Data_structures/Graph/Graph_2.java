package Data_structures.Graph;

import java.util.LinkedList;
import java.util.Queue;
import java.util.Stack;

public class Graph_2 {
	private LinkedList<Integer>[] adj;
	private int V; // number of vertices
	private int E; // number of edges

	public Graph_2(int node) {
		this.V = node;
		this.E = 0;
		this.adj = new LinkedList[node];
		for (int v = 0; v < V; v++) {
			adj[v] = new LinkedList<Integer>();
		}
	}

	public void addEdge(int u, int v) {
		this.adj[u].add(v);
		this.adj[v].add(u);
		E++;
	}

	@Override
	public String toString() {
		StringBuilder sb = new StringBuilder();
		sb.append(V + " vertices, " + E + " edges" + "\n");
		for (int v = 0; v < V; v++) {
			sb.append(v + ": ");
			for (int w : adj[v]) {
				sb.append(w + " ");
			}
			sb.append("\n");
		}
		return sb.toString();

	}

	public void BreathFirstSearch(int s) {
		boolean[] visiter = new boolean[V];
		Queue<Integer> q = new LinkedList<Integer>();
		visiter[s] = true;
		q.offer(s);

		while (!q.isEmpty()) {
			int u = q.poll();
			System.out.print(u + " ");
			for (int v : adj[u]) {
				if (!visiter[v]) {
					visiter[v] = true;
					q.offer(v);
				}
			}
		}
	}

	public void DepthFirstSearch(int s) {
		boolean[] visiter = new boolean[V];
		Stack<Integer> stack = new Stack<Integer>();
		stack.push(s);

		while (!stack.isEmpty()) {
			int u = stack.pop();
			if (!visiter[u]) {
				visiter[u] = true;
				System.out.print(u + " ");
				for (int v : adj[u]) {
					if (!visiter[v]) {
						stack.push(v);
					}
				}
			}
		}

	}

	public static void main(String[] args) {
		Graph_2 graph = new Graph_2(4);
		graph.addEdge(0, 1);
		graph.addEdge(1, 2);
		graph.addEdge(2, 3);
		graph.addEdge(3, 0);
		System.out.println(graph);
		graph.BreathFirstSearch(0);
	}
}
