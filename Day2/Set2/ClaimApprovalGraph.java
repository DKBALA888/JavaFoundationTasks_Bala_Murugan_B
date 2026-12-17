package Day2_Set2;

import java.util.*;

public class ClaimApprovalGraph {

    static class Graph {

        String[] stages;
        int vertices;

        ArrayList<ArrayList<Integer>> adj;

        Graph(String[] stages) {

            this.stages = stages;
            this.vertices = stages.length;

            adj = new ArrayList<>();

            for (int i = 0; i < vertices; i++) {

                adj.add(new ArrayList<>());
            }
        }


        public void addEdge(int from, int to) {


            if (!adj.get(from).contains(to)) {

                adj.get(from).add(to);

            } else {

                System.out.println("Duplicate Edge Ignored: " +
                    stages[from] + " -> " + stages[to]);
            }
        }


        public void bfs(int start, int end) {

            if (vertices == 0) {

                System.out.println("Graph is Empty");
                return;
            }

            if (start < 0 || start >= vertices ||
                end < 0 || end >= vertices) {

                System.out.println("Invalid Stage");
                return;
            }

            boolean[] visited = new boolean[vertices];

            int[] parent = new int[vertices];

            Arrays.fill(parent, -1);

            Queue<Integer> queue = new ArrayDeque<>();

            queue.offer(start);

            visited[start] = true;

            while (!queue.isEmpty()) {

                int current = queue.poll();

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

                System.out.println("No Path Found");
                return;
            }


            ArrayList<String> path = new ArrayList<>();

            int current = end;

            while (current != -1) {

                path.add(stages[current]);

                current = parent[current];
            }

            Collections.reverse(path);

            System.out.println("Shortest Path: " +
                               String.join(" -> ", path));

            System.out.println("Number of Transitions: " +
                               (path.size() - 1));
        }


        public boolean dfs(int current, int[] state) {

            state[current] = 1;

            for (int next : adj.get(current)) {


                if (state[next] == 1) {

                    return true;
                }

                if (state[next] == 0) {

                    if (dfs(next, state)) {

                        return true;
                    }
                }
            }

            state[current] = 2;

            return false;
        }


        public boolean hasCycle() {

            int[] state = new int[vertices];

            for (int i = 0; i < vertices; i++) {

                if (state[i] == 0) {

                    if (dfs(i, state)) {

                        return true;
                    }
                }
            }

            return false;
        }
    }

    public static void main(String[] args) {

        String[] stages = {

            "Registration",
            "Assessment",    
            "Surveyor",      
            "Settlement"     
        };

        Graph graph = new Graph(stages);

        graph.addEdge(0, 1);

        graph.addEdge(1, 2);

        graph.addEdge(2, 3);

        graph.addEdge(1, 3);


        System.out.println("===== BFS SHORTEST PATH =====");

        graph.bfs(0, 3);


        System.out.println("\n===== DFS CYCLE DETECTION =====");

        System.out.println("Cycle Found: " +
                           graph.hasCycle());


        System.out.println("\n===== DUPLICATE EDGE TEST =====");

        graph.addEdge(0, 1);


        System.out.println("\n===== UNREACHABLE PATH TEST =====");

        graph.bfs(3, 0);


        System.out.println("\n===== CIRCULAR DEPENDENCY TEST =====");

        graph.addEdge(3, 1);

        System.out.println("Cycle Found: " +
                           graph.hasCycle());


        System.out.println("\n===== EMPTY INPUT TEST =====");

        Graph empty = new Graph(new String[]{});

        empty.bfs(0, 0);

        System.out.println("Cycle Found: " +
                           empty.hasCycle());


        System.out.println("\n===== COMPLEXITY =====");

        System.out.println("BFS Time: O(V + E)");

        System.out.println("DFS Time: O(V + E)");

        System.out.println("Graph Storage: O(V + E)");

        System.out.println("Auxiliary Space: O(V)");
    }
}
Output:
===== BFS SHORTEST PATH =====
Shortest Path: Registration -> Assessment -> Settlement
Number of Transitions: 2

===== DFS CYCLE DETECTION =====
Cycle Found: false

===== DUPLICATE EDGE TEST =====
Duplicate Edge Ignored: Registration -> Assessment

===== UNREACHABLE PATH TEST =====
No Path Found

===== CIRCULAR DEPENDENCY TEST =====
Cycle Found: true

===== EMPTY INPUT TEST =====
Graph is Empty
Cycle Found: false

===== COMPLEXITY =====
BFS Time: O(V + E)
DFS Time: O(V + E)
Graph Storage: O(V + E)
Auxiliary Space: O(V)
