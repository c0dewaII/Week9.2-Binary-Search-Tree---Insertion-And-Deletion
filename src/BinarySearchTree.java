/**
 * BinarySearchTree.java
 *
 * Your Name:        Buse Melek Yorulmaz
 * Your Student ID:  250444030
 * Your Date:        14.12.2026
 */
import java.util.Scanner;

public class BinarySearchTree {

    static class Node {
        int data;
        Node left;
        Node right;

        Node(int data) {
            this.data = data;
            this.left = null;
            this.right = null;
        }
    }

    public static Node insert(Node node, int value) {
        if (node == null) {
            return new Node(value);
        }

        if (value < node.data) {
            node.left = insert(node.left, value);
        } else if (value > node.data) {
            node.right = insert(node.right, value);
        }

        return node;
    }

    public static Node findMin(Node node) {
        Node current = node;
        while (current != null && current.left != null) {
            current = current.left;
        }
        return current;
    }

    public static Node delete(Node node, int value) {
        if (node == null) {
            return null;
        }

        if (value < node.data) {
            node.left = delete(node.left, value);
        } else if (value > node.data) {
            node.right = delete(node.right, value);
        } else {
            //Case 1: leaf node (no children)
            if (node.left == null && node.right == null) {
                return null;
            }

            //Case 2: node with one child
            if (node.left == null) {
                return node.right;
            }
            if (node.right == null) {
                return node.left;
            }

            //Case 3: node with two children (inorder successor)
            Node successor = findMin(node.right);
            node.data = successor.data;
            node.right = delete(node.right, successor.data);
        }

        return node;
    }

    public static void inorder(Node root) {
        if (root == null) {
            return;
        }
        inorder(root.left);
        System.out.print(root.data + " ");
        inorder(root.right);
    }

    public static void preorder(Node root) {
        if (root == null) {
            return;
        }
        System.out.print(root.data + " ");
        preorder(root.left);
        preorder(root.right);
    }

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        Node root = null;

        //reading number of elements
        System.out.print("Enter the number of elements: ");
        int n = input.nextInt();

        //inserting elements
        System.out.println("Enter " + n + " elements:");

        for (int i = 0; i < n; i++) {
            int value = input.nextInt();
            root = insert(root, value);
        }

        //displaying initial tree with inorder and preorder
        System.out.println("\nInitial BST:");

        System.out.print("Inorder: ");
        inorder(root);

        System.out.print("\nPreorder: ");
        preorder(root);

        //Case 1: deleting a leaf node (20)
        System.out.print("\n\nEnter a leaf node to delete: ");
        int leafValue = input.nextInt();

        root = delete(root, leafValue);

        System.out.println("After deleting the leaf node:");
        System.out.print("Inorder: ");
        inorder(root);

        //Case 2: deleting a node with one child (60)
        System.out.print("\n\nEnter a node with one child to delete: ");
        int oneChildValue = input.nextInt();

        root = delete(root, oneChildValue);

        System.out.println("After deleting the node with one child:");
        System.out.print("Inorder: ");
        inorder(root);

        //Case 3: deleting a node with two children (70)
        System.out.print("\n\nEnter a node with two children to delete: ");
        int twoChildrenValue = input.nextInt();

        root = delete(root, twoChildrenValue);

        System.out.println("After deleting the node with two children:");
        System.out.print("Inorder: ");
        inorder(root);

        //displaying final tree
        System.out.println("\n\nFinal BST:");

        System.out.print("Preorder: ");
        preorder(root);
        System.out.println();

        input.close();
    }
}

/* Expected Output:

Enter the number of elements: 8
Enter 8 elements: 50 30 70 20 40 60 80 65

Initial BST:
Inorder: 20 30 40 50 60 65 70 80
Preorder: 50 30 20 40 70 60 65 80

Enter a leaf node to delete: 20
After deleting the leaf node:
Inorder: 30 40 50 60 65 70 80

Enter a node with one child to delete: 60
After deleting the node with one child:
Inorder: 30 40 50 65 70 80

Enter a node with two children to delete: 70
After deleting the node with two children:
Inorder: 30 40 50 65 80

Final BST:
Preorder: 50 30 40 80 65
*/