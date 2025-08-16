import java.util.*;

class Node {
    int val;
    Node left, right;
    Node(int v) { val = v; }
}

public class DiameterOfTree {
    static int diameter = 0;

    static int depth(Node root) {
        if (root == null) return 0;
        int left = depth(root.left);
        int right = depth(root.right);
        diameter = Math.max(diameter, left + right);
        return 1 + Math.max(left, right);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt(); // number of nodes
        Map<Integer, Node> map = new HashMap<>();
        for (int i=1; i<=n; i++) map.put(i, new Node(i));

        for (int i=0; i<n; i++) {
            int parent = sc.nextInt();
            int left = sc.nextInt();
            int right = sc.nextInt();
            Node p = map.get(parent);
            if (left != -1) p.left = map.get(left);
            if (right != -1) p.right = map.get(right);
        }

        depth(map.get(1)); // assuming 1 is root
        System.out.println(diameter);
    }
}
