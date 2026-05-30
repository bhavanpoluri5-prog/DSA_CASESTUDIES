class Node {
    int productId;
    Node left, right;

    Node(int productId) {
        this.productId = productId;
        left = right = null;
    }
}

public class RetailMind {

    Node root;

    Node insert(Node root, int productId) {
        if (root == null)
            return new Node(productId);

        if (productId < root.productId)
            root.left = insert(root.left, productId);
        else if (productId > root.productId)
            root.right = insert(root.right, productId);

        return root;
    }

    Node search(Node root, int productId) {
        if (root == null || root.productId == productId)
            return root;

        if (productId < root.productId)
            return search(root.left, productId);

        return search(root.right, productId);
    }

    void inorder(Node root) {
        if (root != null) {
            inorder(root.left);
            System.out.print(root.productId + " ");
            inorder(root.right);
        }
    }

    public static void main(String[] args) {

        RetailMind inventory = new RetailMind();

        inventory.root = inventory.insert(inventory.root, 101);
        inventory.root = inventory.insert(inventory.root, 50);
        inventory.root = inventory.insert(inventory.root, 150);
        inventory.root = inventory.insert(inventory.root, 25);
        inventory.root = inventory.insert(inventory.root, 75);

        System.out.println("Inventory Products:");
        inventory.inorder(inventory.root);

        Node result = inventory.search(inventory.root, 75);

        if (result != null)
            System.out.println("\n\nProduct ID 75 Found");
        else
            System.out.println("\n\nProduct Not Found");
    }
}
