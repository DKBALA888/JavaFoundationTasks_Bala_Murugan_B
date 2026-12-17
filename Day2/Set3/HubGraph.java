package Day2_Set3;

import java.util.*;

public class HubGraph {

    static class Graph {

        int vertices;

        ArrayList<ArrayList<Integer>> adj;

        Graph(int vertices) {

            this.vertices = vertices;

            adj = new ArrayList<>();

            for (int i = 0; i < vertices; i++) {

                adj.add(new ArrayList<>());
            }
        }


        public void addRoute(int from, int to) {

            int u = from - 101;
            int v = to - 101;

            adj.get(u).add(v);
            adj.get(v).add(u);
        }


        public void display() {

            for (int i = 0; i < vertices; i++) {

                System.out.print((i + 101) + " -> ");

                for (int next : adj.get(i)) {

                    System.out.print((next + 101) + " ");
                }

                System.out.println();
            }
        }


        public void bfs(int source, int destination) {

            int start = source - 101;
            int end = destination - 101;

            boolean[] visited = new boolean[vertices];

            int[] parent = new int[vertices];

            Arrays.fill(parent, -1);

            Queue<Integer> queue = new ArrayDeque<>();

            queue.offer(start);

            visited[start] = true;

            int count = 0;

            while (!queue.isEmpty()) {

                int current = queue.poll();

                count++;

                if (current == end) {

                    break;
                }

                for (int next : adj.get(current)) {

                    if (!visited[next]) {

                        visited[next] = true;

                        parent[next] = current;

                        queue.offer(next);
                    }
                }
            }

            if (!visited[end]) {

                System.out.println("No Route Found");

                return;
            }


            ArrayList<Integer> path = new ArrayList<>();

            int current = end;

            while (current != -1) {

                path.add(current + 101);

                current = parent[current];
            }

            Collections.reverse(path);

            System.out.println("Shortest Route: " + path);

            System.out.println("Minimum Hops: " +
                               (path.size() - 1));

            System.out.println("Hubs Processed: " + count);
        }


        public int dfsVisit(int current, boolean[] visited) {

            visited[current] = true;

            System.out.print((current + 101) + " ");

            int count = 1;

            for (int next : adj.get(current)) {

                if (!visited[next]) {

                    count += dfsVisit(next, visited);
                }
            }

            return count;
        }


        public void dfs(int source) {

            boolean[] visited = new boolean[vertices];

            int start = source - 101;

            System.out.print("Reachable Hubs: ");

            int count = dfsVisit(start, visited);

            System.out.println();

            System.out.println("Total Reachable Hubs: " +
                               count);
        }
    }

    public static void main(String[] args) {

        Graph graph = new Graph(10);


        graph.addRoute(101, 102);
        graph.addRoute(101, 103);

        graph.addRoute(102, 104);
        graph.addRoute(102, 105);

        graph.addRoute(103, 106);
        graph.addRoute(103, 107);

        graph.addRoute(104, 108);
        graph.addRoute(105, 108);

        graph.addRoute(106, 109);
        graph.addRoute(107, 109);

        graph.addRoute(108, 110);
        graph.addRoute(109, 110);

        System.out.println("Total Hubs: 10");
        System.out.println("Total Direct Routes: 12");


        System.out.println("\n===== ADJACENCY LIST =====");

        graph.display();


        System.out.println("\n===== BFS SHORTEST ROUTE =====");

        System.out.println("Source Hub: 101");

        System.out.println("Destination Hub: 110");

        graph.bfs(101, 110);


        System.out.println("\n===== DFS REACHABLE HUBS =====");

        System.out.println("Central Depot: 101");

        graph.dfs(101);


        System.out.println("\n===== COMPLEXITY =====");

        System.out.println("BFS Time: O(V + E)");

        System.out.println("DFS Time: O(V + E)");

        System.out.println("BFS Auxiliary Space: O(V)");

        System.out.println("DFS Auxiliary Space: O(V)");

        System.out.println("Graph Storage: O(V + E)");
    }
}
Output:
Total Hubs: 10
Total Direct Routes: 12

===== ADJACENCY LIST =====
101 -> 102 103 
102 -> 101 104 105 
103 -> 101 106 107 
104 -> 102 108 
105 -> 102 108 
106 -> 103 109 
107 -> 103 109 
108 -> 104 105 110 
109 -> 106 107 110 
110 -> 108 109 

===== BFS SHORTEST ROUTE =====
Source Hub: 101
Destination Hub: 110
Shortest Route: [101, 102, 104, 108, 110]
Minimum Hops: 4
Hubs Processed: 10

===== DFS REACHABLE HUBS =====
Central Depot: 101
Reachable Hubs: 101 102 104 108 105 110 109 106 103 107 
Total Reachable Hubs: 10

===== COMPLEXITY =====
BFS Time: O(V + E)
DFS Time: O(V + E)
BFS Auxiliary Space: O(V)
DFS Auxiliary Space: O(V)
Graph Storage: O(V + E)
