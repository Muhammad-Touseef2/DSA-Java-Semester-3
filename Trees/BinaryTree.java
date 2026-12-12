public class BinaryTree {
    private Object root;
    private BinaryTree left, right;

    public BinaryTree(Object root) {
        this.root = root;
    }

    public BinaryTree(Object root, BinaryTree left, BinaryTree right) {
        this.root = root;
        this.left = left;
        this.right = right;
    }

    public void setRoot(Object root) {
        this.root = root;
    }

    public Object getRoot() {
        return root;
    }

    public void setLeft(BinaryTree left) {
        this.left = left;
    }

    public BinaryTree getLeft() {
        return left;
    }

    public void setRight(BinaryTree right) {
        this.right = right;
    }

    public BinaryTree getRight() {
        return right;
    }

    public String toString() {
        StringBuffer sb = new StringBuffer();
        sb.append(root);
        if (left != null) {
            sb.append(left);
        }
        if (right != null) {
            sb.append(right);
        }
        return sb + " ";
    }

    public String toStringInOrder() {
        StringBuffer sb = new StringBuffer();
        if (left != null) {
            sb.append(left);
        }
        sb.append(root);
        if (right != null) {
            sb.append(right);
        }
        return sb + " ";
    }

    public String toStringPostOrder() {
        StringBuffer sb = new StringBuffer();
        if (left != null) {
            sb.append(left);
        }
        if (right != null) {
            sb.append(right);
        }
        sb.append(root);
        return sb + " ";
    }

    public boolean isleaf() {
        return left == null && right == null;
    }

    public int size() {
        if (left == null && right == null) {
            return 1;
        }
        if (left == null) {
            return 1 + right.size();
        }
        if (right == null) {
            return 1 + left.size();
        }
        return 1 + left.size() + right.size();
    }

    

    public static void main(String[] args) {
        BinaryTree B = new BinaryTree("B");
        BinaryTree D = new BinaryTree("D");
        BinaryTree E = new BinaryTree("E");
        BinaryTree C = new BinaryTree("C", D, E);
        BinaryTree A = new BinaryTree("A", B, C);

        System.out.println(A.getLeft().getRoot());
        System.out.println("Pre order traversal : " + A);
        System.out.println("In order traversal : " + A.toStringInOrder());
        System.out.println("Post order traversal : " + A.toStringPostOrder());
    }
}