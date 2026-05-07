
public class BinarySearchTree {

    BinarySearchTreeNode root;

    public BinarySearchTree(BinarySearchTreeNode root) {
        this.root = root;
    }

    public BinarySearchTree() {
        this(null);
    }

    public void insert(int newValue) {
        if (root == null) { //tree is empty
            root = new BinarySearchTreeNode(newValue);
            return;
        }
        BinarySearchTreeNode temp = root;
        BinarySearchTreeNode prev = root;
        while (temp != null) {
            prev = temp;
            if (newValue > temp.info) {
                temp = temp.right;
            } else {
                temp = temp.left;
            }
        } //when loop terminates prev will point to parent of the new node;
        if (newValue >= prev.info) {
            prev.right = new BinarySearchTreeNode(newValue);
        } else {
            prev.left = new BinarySearchTreeNode(newValue);
        }
    }

    public void preOrdertraversal(BinarySearchTreeNode p) {
        if (p == null) {
            return; //anchor of our recursion

        }
        p.visit();
        preOrdertraversal(p.left);
        preOrdertraversal(p.right);
    }

    public void inOrdertraversal(BinarySearchTreeNode p) {
        if (p == null) {
            return; //anchor of our recursion

        }
        inOrdertraversal(p.left);
        p.visit();
        inOrdertraversal(p.right);
    }

    public void postOrdertraversal(BinarySearchTreeNode p) {
        if (p == null) {
            return; //anchor of our recursion

        }
        postOrdertraversal(p.left);
        postOrdertraversal(p.right);
        p.visit();
    }

    public BinarySearchTreeNode search(int key) {
        BinarySearchTreeNode temp = root;
        while (temp != null) {
            if (key == temp.info) {
                System.out.println("Found " + key);
                return temp;
            } else if (key >= temp.info) {
                temp = temp.right;
            } else {
                temp = temp.left;
            }
        }
        System.out.println("No " + key + " on the tree.");
        return temp;
    }

    public BinarySearchTreeNode deleteByMerging(int key) {
        BinarySearchTreeNode p = root, prev = root, deletedNode = null, tmp = null;
        while (p != null && p.info != key) {
            prev = p;
            if (key >= p.info) {
                p = p.right;
            } else {
                p = p.left;
            }
        }
        deletedNode = p;
        if (deletedNode.right == null && deletedNode.left == null) { // deleted node is the leaf
            if (deletedNode.info >= prev.info) {
                prev.right = null;
            } else {
                prev.left = null;
            }
        } else {
            if (p != null && p.info == key) {
                if (p.right == null) {
                    p = p.left;
                } else if (p.left == null) {
                    p = p.right;
                } else { //merging
                    tmp = p.left; //find right most node of the left subtree
                    while (tmp.right != null) {
                        tmp = tmp.right;
                    }
                    tmp.right = p.right;
                    p = p.left;
                }
                if (deletedNode == root) {
                    root = p;
                } else if (prev.left == deletedNode) {
                    prev.left = p;
                } else {
                    prev.right = p;
                }
            }
        }

        return deletedNode;
    }

    public BinarySearchTreeNode deleteByCopying(int key) {
        BinarySearchTreeNode x = null;
        return x;
    }
}
