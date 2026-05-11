public class BST {

    public TreeNode root;


    public BST(){
        this.root = null;
    }

    public void insert(int data){
        root = insertNode(root, data);
    }

    public TreeNode insertNode(TreeNode root, int data) {
        TreeNode newNode = new TreeNode(data);

        if (root == null) {
            root = newNode;
            return root;
        }else{

            if (data <= root.data) {
                root.left = insertNode(root.left, data);
            }else{
                root.right = insertNode(root.right, data);
            }
            return root;
        }
    }

}
