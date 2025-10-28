package PEP_Classes;

// public class BFS_Tree {
// }
import java.util.*;

class TreeNode {
    int value;
    List<TreeNode> children;

    // Constructor to initialize a tree node
    public TreeNode(int value) {
        this.value = value;
        this.children = new ArrayList<>();
    }
}

public class BFS_Tree {
    
    // BFS function to traverse the tree
    public static void bfs(TreeNode root) {
        if (root == null) {
            return;
        }

        // Initialize the queue
        Queue<TreeNode> queue = new LinkedList<>();
        queue.offer(root);  // Enqueue the root node

        while (!queue.isEmpty()) {
            // Dequeue a node from the front of the queue
            TreeNode currentNode = queue.poll();
            
            // Process the current node (print its value in this case)
            System.out.print(currentNode.value + " ");

            // Enqueue all the children of the current node
            for (TreeNode child : currentNode.children) {
                queue.offer(child);
            }
        }
    }

    public static void main(String[] args) {
        // Create tree nodes
        TreeNode root = new TreeNode(1);
        TreeNode child1 = new TreeNode(2);
        TreeNode child2 = new TreeNode(3);
        TreeNode child3 = new TreeNode(4);
        TreeNode child4 = new TreeNode(5);

        // Build the tree
        root.children.add(child1);
        root.children.add(child2);
        child1.children.add(child3);
        child1.children.add(child4);

        // Perform BFS traversal
        System.out.println("BFS Traversal of the Tree:");
        bfs(root);
        System.out.println();
    }
}
