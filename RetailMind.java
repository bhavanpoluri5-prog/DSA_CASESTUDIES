class Node {
    int productId;
    String productName;
    Node left, right;

    public Node(int productId, String productName) {
        this.productId = productId;
        this.productName = productName;
        left = right = null;
    }
}

public class RetailMind {

    Node root;

    // Insert Product
    Node insert(Node root, int productId, String productName) {
        if (root == null) {
            return new Node(productId, productName);
        }

        if (productId < root.productId)
            root.left = insert(root.left, productId, productName);
        else if (productId > root.productId)
            root.right = insert(root.right, productId, productName);

        return root;
    }

    // Search Product
    Node search(Node root, int productId) {
        if (root == null || root.productId == productId)
            return root;

        if (productId < root.productId)
            return search(root.left, productId);

        return search(root.right, productId);
    }

    // Find Minimum Value Node
    Node minValueNode(Node node) {
        Node current = node;

        while (current.left != null)
            current = current.left;

        return current;
    }

    // Delete Product
    Node delete(Node root, int productId) {

        if (root == null)
            return root;

        if (productId < root.productId)
            root.left = delete(root.left, productId);

        else if (productId > root.productId)
            root.right = delete(root.right, productId);

        else {

            if (root.left == null)
                return root.right;

            else if (root.right == null)
                return root.left;

            Node temp = minValueNode(root.right);

            root.productId = temp.productId;
            root.productName = temp.productName;

            root.right = delete(root.right, temp.productId);
        }

        return root;
    }

    // Display Inventory
    void inorder(Node root) {
        if (root != null) {
            inorder(root.left);
            System.out.println(root.productId + " - " + root.productName);
            inorder(root.right);
        }
    }

    public static void main(String[] args) {

        RetailMind inventory = new RetailMind();

        inventory.root = inventory.insert(inventory.root, 101, "Milk");
        inventory.root = inventory.insert(inventory.root, 50, "Bread");
        inventory.root = inventory.insert(inventory.root, 150, "Rice");
        inventory.root = inventory.insert(inventory.root, 25, "Butter");

        System.out.println("Inventory Products:");
        inventory.inorder(inventory.root);

        System.out.println("\nSearching Product ID 101:");

        Node result = inventory.search(inventory.root, 101);

        if (result != null)
            System.out.println("Found: " + result.productName);
        else
            System.out.println("Product Not Found");

        System.out.println("\nDeleting Product ID 50");

        inventory.root = inventory.delete(inventory.root, 50);

        System.out.println("\nUpdated Inventory:");

        inventory.inorder(inventory.root);
    }
}