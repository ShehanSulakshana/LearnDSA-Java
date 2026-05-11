import com.sun.source.tree.Tree;

public class TreeNode {

    int data;
    TreeNode left;
    TreeNode right;

    TreeNode(int data) {
        this.data = data;
        this.right = this.left = null;
    }
}
