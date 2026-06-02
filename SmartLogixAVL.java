import java.util.*;

class Node {
    int shipmentId;
    int height;
    Node left, right;

    Node(int id) {
        this.shipmentId = id;
        this.height = 1;
    }
}

public class SmartLogixAVL {
    private Node root;

    private int height(Node n) {
        return (n == null) ? 0 : n.height;
    }

    private int getBalance(Node n) {
        return (n == null) ? 0 : height(n.left) - height(n.right);
    }

    private Node rightRotate(Node y) {
        Node x = y.left;
        Node T2 = x.right;
        x.right = y;
        y.left = T2;
        y.height = Math.max(height(y.left), height(y.right)) + 1;
        x.height = Math.max(height(x.left), height(x.right)) + 1;
        return x;
    }

    private Node leftRotate(Node x) {
        Node y = x.right;
        Node T2 = y.left;
        y.left = x;
        x.right = T2;
        x.height = Math.max(height(x.left), height(x.right)) + 1;
        y.height = Math.max(height(y.left), height(y.right)) + 1;
        return y;
    }

    public void insert(int shipmentId) {
        root = insertRec(root, shipmentId);
    }

    private Node insertRec(Node node, int shipmentId) {
        if (node == null) return new Node(shipmentId);

        if (shipmentId < node.shipmentId) {
            node.left = insertRec(node.left, shipmentId);
        } else if (shipmentId > node.shipmentId) {
            node.right = insertRec(node.right, shipmentId);
        } else {
            return node;
        }

        node.height = 1 + Math.max(height(node.left), height(node.right));
        int balance = getBalance(node);

        // LL Rotation
        if (balance > 1 && shipmentId < node.left.shipmentId) {
            System.out.println("  -> LL Rotation at pivot " + node.shipmentId);
            return rightRotate(node);
        }
        // RR Rotation
        if (balance < -1 && shipmentId > node.right.shipmentId) {
            System.out.println("  -> RR Rotation at pivot " + node.shipmentId);
            return leftRotate(node);
        }
        // LR Rotation
        if (balance > 1 && shipmentId > node.left.shipmentId) {
            System.out.println("  -> LR Rotation at pivot " + node.shipmentId);
            node.left = leftRotate(node.left);
            return rightRotate(node);
        }
        // RL Rotation
        if (balance < -1 && shipmentId < node.right.shipmentId) {
            System.out.println("  -> RL Rotation at pivot " + node.shipmentId);
            node.right = rightRotate(node.right);
            return leftRotate(node);
        }

        return node;
    }

    public void displayTreeDesc(Node node, int level) {
        if (node != null) {
            displayTreeDesc(node.right, level + 1);
            for (int i = 0; i < level; i++) System.out.print("    ");
            int bf = getBalance(node);
            System.out.println(node.shipmentId + "(bf=" + bf + ")");
            displayTreeDesc(node.left, level + 1);
        }
    }

    public List<Integer> getTopK(int k) {
        List<Integer> result = new ArrayList<>();
        collectRightToLeft(root, result, k);
        return result;
    }

    private void collectRightToLeft(Node node, List<Integer> res, int k) {
        if (node == null || res.size() >= k) return;
        collectRightToLeft(node.right, res, k);
        if (res.size() < k) res.add(node.shipmentId);
        collectRightToLeft(node.left, res, k);
    }

    public static void main(String[] args) {
        SmartLogixAVL tree = new SmartLogixAVL();
        int[] shipments = {32400, 28800, 36000, 25200, 39600, 21600, 43200, 18000, 46800, 14400, 50400};

        System.out.println("LOGISTICS INDICES INSERTION (Arrival Sequence)");
        System.out.println("Insertion order: " + Arrays.toString(shipments));
        System.out.println("\nRotations that occurred:");
        
        for (int id : shipments) {
            System.out.print("After inserting " + id);
            tree.insert(id);
        }

        System.out.println("\nFINAL SHIPMENT AVL TREE STRUCTURE (Visual Hierarchy):");
        tree.displayTreeDesc(tree.root, 0);

        int k = 5;
        System.out.println("\nHIGH-PRIORITY ROUTING VERIFICATION (k = " + k + ")");
        System.out.println("Top 5 Shipment IDs (Highest first): " + tree.getTopK(k));
        System.out.println("Time Complexity (worst case): O(min(n, k) + log n)");
        System.out.println("\nAVL Trees provide balanced indexing boundaries avoiding structural decay.");
    }
}
