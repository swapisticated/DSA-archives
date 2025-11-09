package dfs;

import java.util.*;

public class EventualSafeNodes {
    public static void main(String[] args) {
//        int[][] graph = {
//                {1, 2},
//                {2, 3},
//                {5},
//                {0},
//                {5},
//                {},
//                {}
//        };
//        int[][] graph = { {}, {}, {}, {} };

//        int[][] graph = { {0} };
//        int[][] graph = {
//                {1},
//                {2},
//                {0},
//                {} // node 3 is standalone
//        };

        int[][] graph = {
                {1, 2},
                {2, 3},
                {5},
                {0},
                {5},
                {},
                {}
        };

//        int[][] graph = {
//                {1},
//                {2},
//                {3},
//                {4},
//                {0}
//        };

//        int[][] graph = {
//                {1},
//                {2},
//                {3},
//                {}
//        };


        // Call your function here
        List<Integer> safeNodes = eventualSafeNodes(graph);

        // Print result
        System.out.println(safeNodes);
    }

    private static List<Integer> eventualSafeNodes(int[][] graph) {
        // create array to track states ot each node
        // 0 = unvisited, 1 = visiting (currently in path), 2 = safe (no cycle reachable)

        int n = graph.length;
        int[] states = new int[n];
        List<Integer> res = new ArrayList<>();

        //loop over every node in graph
        for(int i = 0; i<n; i++){
            //for each node run dfs
            if(dfs(i, graph, states)){
                res.add(i);
            }
        }
        return res;

    }

    private static boolean dfs(int node, int[][] graph, int[] state) {
        // helper
        // A. If node is already marked safe → return true
        if(state[node]==2) return true;

        //if a node is visited again(state[node] = 1) in the same dfs path, its cycle bich, return false
        if(state[node] == 1) return false;

        //mark current node as visited(current)
        state[node] = 1;
//loop through each neighbour if current node
        for(int neighbor : graph[node]){
            if(!dfs(neighbor, graph, state)) return false;
        }
        state[node] = 2;
        return true;


    }
}
