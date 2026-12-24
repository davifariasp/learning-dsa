package dsa.datastructures.binarytrees;

import java.util.LinkedList;

public class BinaryTree {
    public TreeNode root;

    public BinaryTree() {
        root = null;
    }

    // insert
    public void insert(int value) {
        if (root == null) {
            root = new TreeNode(value);
        } else {
            recursiveInsert(root, value);
        }
    }

    private void recursiveInsert(TreeNode node, int value) {
        if (value < node.value){
            if (node.left == null) {
                node.left = new TreeNode(value);
            } else {
                recursiveInsert(node.left, value);
            }
        } else {
            if (node.right == null) {
                node.right = new TreeNode(value);
            } else  {
                recursiveInsert(node.right, value);
            }
        }
    }

    // search
    public boolean search(int value) {
        return searchRecursive(root, value);
    }

    private boolean searchRecursive(TreeNode node, int value) {
        if (node == null) {
            return false;
        }

        if (value == node.value){
            return true;
        } else if (value < node.value){
            return searchRecursive(node.left, value);
        } else {
            return searchRecursive(node.right, value);
        }
    }

    // preorder traversal -> root é o primeiro item || abre no root e vai até chegar no limite da esquerda
    public LinkedList<Integer> preorderTraversal() {
        LinkedList<Integer> result = new LinkedList<>();
        result = preorderRecursive(root, result);
        return result;

    }

    private LinkedList<Integer> preorderRecursive(TreeNode node, LinkedList<Integer> result) {

        if(node != null) {
            result.add(node.value);
            preorderRecursive(node.left, result);
            preorderRecursive(node.right, result);
        }

        return result;
    }

    // inorder traversal -> root no meio || vai abrindo a esquerda até chegar no limite
    public LinkedList<Integer> inorderTraversal() {
        LinkedList<Integer> result = new LinkedList<>();
        result = inorderRecursive(root, result);
        return result;

    }

    private LinkedList<Integer> inorderRecursive(TreeNode node, LinkedList<Integer> result) {

        if(node != null) {
            inorderRecursive(node.left, result);
            result.add(node.value);
            inorderRecursive(node.right, result);
        }

        return result;
    }

    // postorder traversal -> root é o ultimo item || esquerda, depois direita, depois o nó
    public LinkedList<Integer> postorderTraversal() {
        LinkedList<Integer> result = new LinkedList<>();
        return postorderRecursive(root, result);
    }

    private LinkedList<Integer> postorderRecursive(TreeNode node, LinkedList<Integer> result) {

        if(node != null) {
            postorderRecursive(node.left, result);
            postorderRecursive(node.right, result);
            result.add(node.value);
        }

        return result;
    }


}
