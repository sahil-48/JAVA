import java.util.*;

public class TreeMaximumDepth {
    private static final Scanner in = new Scanner(System.in);

    public static void main(String[] args) {
        treeMaximumDepth();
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

    private static int depth(TreeNode n) {
            if (n == null) return 0;
            return 1 + Math.max(depth(n.left), depth(n.right));
        }

    private static void treeMaximumDepth() {
            System.out.print("Enter preorder tree values, using -1 for null nodes: ");
            TreeNode root = readTree();
            System.out.println("Maximum depth: " + depth(root));
        }
}

