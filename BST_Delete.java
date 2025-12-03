public class BST_Delete {

    static class Node {
        int key;
        Node left, right;

        Node(int key) {
            this.key = key;
        }
    }

    private Node root;

    public void insert(int key) {
        root = insertRec(root, key);
    }

    private Node insertRec(Node node, int key) {
        if (node == null) return new Node(key);

        if (key < node.key)
            node.left = insertRec(node.left, key);
        else if (key > node.key)
            node.right = insertRec(node.right, key);

        return node;
    }

    public void delete(int key) {
        root = deleteRec(root, key);
    }

    private Node deleteRec(Node node, int key) {
        if (node == null) return null;

        if (key < node.key) {
            node.left = deleteRec(node.left, key);
        } else if (key > node.key) {
            node.right = deleteRec(node.right, key);
        } else {
            if (node.left == null) return node.right;
            if (node.right == null) return node.left;

            Node successor = findMin(node.right);
            node.key = successor.key;

            node.right = deleteRec(node.right, successor.key);
        }
        return node;
    }

    private Node findMin(Node node) {
        Node cur = node;
        while (cur.left != null) {
            cur = cur.left;
        }
        return cur;
    }

    public void inorder() {
        inorderRec(root);
        System.out.println();
    }

    private void inorderRec(Node node) {
        if (node == null) return;
        inorderRec(node.left);
        System.out.print(node.key + " ");
        inorderRec(node.right);
    }

    public void preorder() {
        preorderRec(root);
        System.out.println();
    }

    private void preorderRec(Node node) {
        if (node == null) return;
        System.out.print(node.key + " ");
        preorderRec(node.left);
        preorderRec(node.right);
    }

    public static void main(String[] args) {

        BST_Delete bst = new BST_Delete();
        int[] data = {50, 30, 70, 20, 40, 60, 80};

        System.out.println("=== INSERT DATA ===");
        for (int x : data) bst.insert(x);

        System.out.println("Inorder sebelum delete:");
        bst.inorder();

        System.out.println("\nMenghapus node 50 (dua anak)...");
        bst.delete(50);

        System.out.println("\nInorder setelah delete 50:");
        bst.inorder();

        System.out.println("\nPreorder setelah delete:");
        bst.preorder();
    }
}