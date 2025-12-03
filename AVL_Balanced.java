public class AVL_Balanced {

    static class Node {
        int key, height;
        Node left, right;

        Node(int key) {
            this.key = key;
            this.height = 1;
        }
    }

    static int height(Node N) {
        if (N == null) return 0;
        return N.height;
    }

    static int getBalance(Node N) {
        if (N == null) return 0;
        return height(N.left) - height(N.right);
    }

    static Node rightRotate(Node y) {
        Node x = y.left;
        Node T2 = x.right;

        x.right = y;
        y.left = T2;

        y.height = Math.max(height(y.left), height(y.right)) + 1;
        x.height = Math.max(height(x.left), height(x.right)) + 1;

        System.out.println(">> Rotasi Kanan (LL Case)");
        return x;
    }

    static Node leftRotate(Node x) {
        Node y = x.right;
        Node T2 = y.left;

        y.left = x;
        x.right = T2;

        x.height = Math.max(height(x.left), height(x.right)) + 1;
        y.height = Math.max(height(y.left), height(y.right)) + 1;

        System.out.println(">> Rotasi Kiri (RR Case)");
        return y;
    }

    static Node insert(Node node, int key) {

        if (node == null) return new Node(key);

        if (key < node.key)
            node.left = insert(node.left, key);
        else if (key > node.key)
            node.right = insert(node.right, key);
        else
            return node;

        node.height = 1 + Math.max(height(node.left), height(node.right));

        int balance = getBalance(node);

        if (balance > 1 && key < node.left.key)
            return rightRotate(node);

        if (balance < -1 && key > node.right.key)
            return leftRotate(node);

        if (balance > 1 && key > node.left.key) {
            System.out.println(">> Rotasi Kiri-Kanan (LR Case)");
            node.left = leftRotate(node.left);
            return rightRotate(node);
        }

        if (balance < -1 && key < node.right.key) {
            System.out.println(">> Rotasi Kanan-Kiri (RL Case)");
            node.right = rightRotate(node.right);
            return leftRotate(node);
        }

        return node;
    }

    static void preorder(Node root) {
        if (root != null) {
            System.out.print(root.key + " ");
            preorder(root.left);
            preorder(root.right);
        }
    }

    public static void main(String[] args) {
        Node root = null;

        System.out.println("=== BALANCING AVL TREE ===");
        System.out.println("Insert: 30, 20, 10");
        root = insert(root, 30);
        root = insert(root, 20);
        root = insert(root, 10);

        System.out.println("\nPreorder setelah insert:");
        preorder(root);
        System.out.println();

        System.out.println("\nInsert: 40, 50");
        root = insert(root, 40);
        root = insert(root, 50);

        System.out.println("Preorder sekarang:");
        preorder(root);
        System.out.println();

        System.out.println("\nInsert: 25 (LR Case)");
        root = insert(root, 25);
        preorder(root);
        System.out.println();

        System.out.println("\nInsert: 60 (RL Case)");
        root = insert(root, 60);
        preorder(root);
        System.out.println();
    }
}