import java.util.*;

public class NumberOfProvinces {

    public static void dfs(boolean vis[], ArrayList<ArrayList<Integer>> adjls, int i) {
        vis[i] = true;

        for (Integer x : adjls.get(i)) {
            if (!vis[x]) {
                dfs(vis, adjls, x);
            }
        }
    }

    public static int number_of_p(ArrayList<ArrayList<Integer>> adj, int n) {

        // convert adjacency matrix to list
        ArrayList<ArrayList<Integer>> adjls = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            adjls.add(new ArrayList<>());
        }

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                if (adj.get(i).get(j) == 1 && i != j) {
                    adjls.get(i).add(j);
                    adjls.get(j).add(i);
                }
            }
        }

        boolean[] vis = new boolean[n];
        int cnt = 0;

        for (int i = 0; i < n; i++) {
            if (!vis[i]) {
                cnt++;
                dfs(vis, adjls, i);
            }
        }
        return cnt;
    }

    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the size of adjacency matrix:");
        int n = sc.nextInt();

        ArrayList<ArrayList<Integer>> adj = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            ArrayList<Integer> row = new ArrayList<>();
            for (int j = 0; j < n; j++) {
                row.add(sc.nextInt());
            }
            adj.add(row);
        }

        int ans = number_of_p(adj, n);
        System.out.println(ans);
    }
}
