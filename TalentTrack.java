class Node {
    int studentId;
    String studentName;
    Node left, right;
    int height;

    Node(int studentId, String studentName) {
        this.studentId = studentId;
        this.studentName = studentName;
        this.height = 1;
    }
}

public class TalentTrack {

    Node root;

    int height(Node n) {
        return (n == null) ? 0 : n.height;
    }

    int getBalance(Node n) {
        return (n == null) ? 0 : height(n.left) - height(n.right);
    }

    Node rightRotate(Node y) {
        Node x = y.left;
        Node t2 = x.right;

        x.right = y;
        y.left = t2;

        y.height = Math.max(height(y.left), height(y.right)) + 1;
        x.height = Math.max(height(x.left), height(x.right)) + 1;

        return x;
    }

    Node leftRotate(Node x) {
        Node y = x.right;
        Node t2 = y.left;

        y.left = x;
        x.right = t2;

        x.height = Math.max(height(x.left), height(x.right)) + 1;
        y.height = Math.max(height(y.left), height(y.right)) + 1;

        return y;
    }

    Node insert(Node node, int id, String name) {

        if (node == null)
            return new Node(id, name);

        if (id < node.studentId)
            node.left = insert(node.left, id, name);
        else if (id > node.studentId)
            node.right = insert(node.right, id, name);
        else
            return node;

        node.height = 1 + Math.max(height(node.left), height(node.right));

        int balance = getBalance(node);

        // LL Rotation
        if (balance > 1 && id < node.left.studentId)
            return rightRotate(node);

        // RR Rotation
        if (balance < -1 && id > node.right.studentId)
            return leftRotate(node);

        // LR Rotation
        if (balance > 1 && id > node.left.studentId) {
            node.left = leftRotate(node.left);
            return rightRotate(node);
        }

        // RL Rotation
        if (balance < -1 && id < node.right.studentId) {
            node.right = rightRotate(node.right);
            return leftRotate(node);
        }

        return node;
    }

    void inorder(Node root) {
        if (root != null) {
            inorder(root.left);
            System.out.println(root.studentId + " -> " + root.studentName);
            inorder(root.right);
        }
    }

    Node search(Node root, int id) {
        if (root == null || root.studentId == id)
            return root;

        if (id < root.studentId)
            return search(root.left, id);

        return search(root.right, id);
    }

    public static void main(String[] args) {

        TalentTrack tree = new TalentTrack();

        tree.root = tree.insert(tree.root, 101, "Rahul");
        tree.root = tree.insert(tree.root, 105, "Priya");
        tree.root = tree.insert(tree.root, 120, "Akash");
        tree.root = tree.insert(tree.root, 135, "Sneha");
        tree.root = tree.insert(tree.root, 150, "Kiran");

        System.out.println("=== TalentTrack Placement Management System ===\n");

        System.out.println("Placed Students (Inorder Traversal):");
        tree.inorder(tree.root);

        Node result = tree.search(tree.root, 120);

        if (result != null) {
            System.out.println("\nStudent Found:");
            System.out.println("ID: " + result.studentId);
            System.out.println("Name: " + result.studentName);
        }

        System.out.println("\nAVL Tree Balanced Successfully");
        System.out.println("All operations execute in O(log n) time.");
    }
}
