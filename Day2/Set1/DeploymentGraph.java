package Day2_Set1;

import java.util.*;

public class DeploymentGraph {

    static class Graph {

        int vertices;

        String[] services;

        ArrayList<ArrayList<Integer>> adj;

        Graph(String[] services) {

            this.services = services;
            this.vertices = services.length;

            adj = new ArrayList<>();

            for (int i = 0; i < vertices; i++) {

                adj.add(new ArrayList<>());
            }
        }


        public void addDependency(int a, int b) {

            adj.get(b).add(a);
        }


        public void bfs() {

            int[] indegree = new int[vertices];

            for (int i = 0; i < vertices; i++) {

                for (int next : adj.get(i)) {

                    indegree[next]++;
                }
            }

            Queue<Integer> queue = new ArrayDeque<>();

            for (int i = 0; i < vertices; i++) {

                if (indegree[i] == 0) {

                    queue.offer(i);
                }
            }

            ArrayList<String> order = new ArrayList<>();

            while (!queue.isEmpty()) {

                int current = queue.poll();

                order.add(services[current]);

                for (int next : adj.get(current)) {

                    indegree[next]--;

                    if (indegree[next] == 0) {

                        queue.offer(next);
                    }
                }
            }

            if (order.size() != vertices) {

                System.out.println(
                    "Circular Dependency Detected!"
                );

            } else {

                System.out.println(
                    String.join(" -> ", order)
                );
            }
        }


        public boolean dfsVisit(int current,
                                int[] state,
                                Stack<Integer> stack) {

            state[current] = 1;

            for (int next : adj.get(current)) {

                // Cycle detected

                if (state[next] == 1) {

                    return false;
                }

                if (state[next] == 0) {

                    if (!dfsVisit(next, state, stack)) {

                        return false;
                    }
                }
            }


            state[current] = 2;

            stack.push(current);

            return true;
        }


        public void dfs() {

            int[] state = new int[vertices];

            Stack<Integer> stack = new Stack<>();

            for (int i = 0; i < vertices; i++) {

                if (state[i] == 0) {

                    if (!dfsVisit(i, state, stack)) {

                        System.out.println(
                            "Circular Dependency Detected!"
                        );

                        return;
                    }
                }
            }

            ArrayList<String> order = new ArrayList<>();

            while (!stack.isEmpty()) {

                order.add(services[stack.pop()]);
            }

            System.out.println(
                String.join(" -> ", order)
            );
        }
    }

    public static void main(String[] args) {

        String[] services = {

            "Cart",          
            "Pricing",       
            "Inventory",     
            "Payment",       
            "Database",      
            "Notification"   
        };

        Graph graph = new Graph(services);


        graph.addDependency(0, 1); 

        graph.addDependency(1, 2); 

        graph.addDependency(0, 3); 

        graph.addDependency(3, 2); 

        graph.addDependency(2, 4); 

        graph.addDependency(2, 5); 

        System.out.println("===== BFS DEPLOYMENT ORDER =====");

        graph.bfs();

        System.out.println("\n===== DFS DEPLOYMENT ORDER =====");

        graph.dfs();


        System.out.println("\n===== CIRCULAR DEPENDENCY TEST =====");

        graph.addDependency(4, 0); 

        System.out.println("BFS Result:");

        graph.bfs();

        System.out.println("\nDFS Result:");

        graph.dfs();

        System.out.println("\n===== COMPLEXITY =====");

        System.out.println("BFS Time: O(V + E)");

        System.out.println("DFS Time: O(V + E)");

        System.out.println("Graph Storage: O(V + E)");

        System.out.println("Auxiliary Space: O(V)");
    }
}
Output:
===== BFS DEPLOYMENT ORDER =====
Database -> Notification -> Inventory -> Pricing -> Payment -> Cart

===== DFS DEPLOYMENT ORDER =====
Notification -> Database -> Inventory -> Payment -> Pricing -> Cart

===== CIRCULAR DEPENDENCY TEST =====
BFS Result:
Circular Dependency Detected!

DFS Result:
Circular Dependency Detected!

===== COMPLEXITY =====
BFS Time: O(V + E)
DFS Time: O(V + E)
Graph Storage: O(V + E)
Auxiliary Space: O(V)

