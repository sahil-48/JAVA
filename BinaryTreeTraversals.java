import java.util.*;

public class BinaryTreeTraversals {
    private static final Scanner in = new Scanner(System.in);

    public static void main(String[] args) {
        treeTraversals();
    }

    private static class TreeNode {
            int value;
            TreeNode left, right;
            TreeNode(int value) { this.value = value; }
        }

    private static TreeNode readTree() {
            int value = in.nextInt();
            if (value == -1) return null;
            TreeNode node = new TreeNode(value);
            node.left = readTree();
            node.right = readTree();
            return node;
        }

    private static void inorder(TreeNode n) { if (n != null) { inorder(n.left); System.out.print(n.value + " "); inorder(n.right); } }

    private static void preorder(TreeNode n) { if (n != null) { System.out.print(n.value + " "); preorder(n.left); preorder(n.right); } }

    private static void postorder(TreeNode n) { if (n != null) { postorder(n.left); postorder(n.right); System.out.print(n.value + " "); } }

    private static void treeTraversals() {
            System.out.print("Enter preorder tree values, using -1 for null nodes: ");
            TreeNode root = readTree();
            System.out.print("Inorder: "); inorder(root); System.out.println();
            System.out.print("Preorder: "); preorder(root); System.out.println();
            System.out.print("Postorder: "); postorder(root); System.out.println();
        }
}

