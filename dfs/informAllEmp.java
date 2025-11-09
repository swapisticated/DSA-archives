package dfs;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class informAllEmp {
    public static void main(String[] args) {
        int n = 6;
        int headID = 2;
        int[] manager = {2,2,-1,2,2,2};
        int[] informTime = {0, 0, 1, 0, 0, 0};

        informAllEmp obj = new informAllEmp();
        int result = obj.numOfMinutes(n, headID, manager, informTime);
        System.out.println("Total time to inform all = " + result); // What's your guess?
    }

    public int numOfMinutes(int n, int headID, int[] manager, int[] informTime){

        //make map to group managers to the list of employee
        Map<Integer, List<Integer>> tree = new HashMap<>();
        for(int i = 0; i< n ; i++){
            int mgr = manager[i]; //manager for current employee
            if(mgr == -1) continue; // if headId, skip
//            tree.computeIfAbsent(mgr, k -> new ArrayList<>()).add(i); // or putIfAbsent
            if (!tree.containsKey(mgr)) {
                tree.put(mgr, new ArrayList<>());// if the map doesn't have the manager, add them and give an arraylist as value
            }
            tree.get(mgr).add(i);//add the ith employee to tha current manager
        }


        return dfs(tree, informTime, headID);// start dfs from head
    }

    private int dfs(Map<Integer, List<Integer>> tree, int[] informTime, int current){

        //basecase check if the manager has any subs
        //if no subs, it is a leaf node, return 0;
        if(!tree.containsKey(current)) return 0;

        // Go through each subordinate and get the time they take
        int maxTime = 0;
        for(int e : tree.get(current)){
            int time = dfs(tree, informTime, e);
            maxTime = Math.max(maxTime,time);
        }

        // Total time is: my informTime + max time among my subordinates
        return informTime[current] + maxTime;
    }


}
