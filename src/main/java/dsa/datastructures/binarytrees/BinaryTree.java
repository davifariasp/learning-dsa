package dsa.datastructures.binarytrees;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.List;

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

    //percorendo da raiz até a folha
    public boolean dfs(int value) {
        return dfsRecursive(root, value);
    }

    private boolean dfsRecursive(TreeNode node, int value) {
        if (node == null) return false;

        System.out.print(node.value + " -> ");

        if (value == node.value) return true;

        return (dfsRecursive(node.left, value)) || (dfsRecursive(node.right, value));
    }

    //percorrendo arvores por nivel
    public boolean bfs(int value) {
        return bfsRecursive(root, value);
    }

    private boolean bfsRecursive(TreeNode node, int value) {
        if (node == null) return false;

        Deque<TreeNode> queue = new ArrayDeque<>();

        queue.push(node);

        while (!queue.isEmpty()) {
            TreeNode temp = queue.remove();

            System.out.print(temp.value + " -> ");

            if(temp.value == value){
                return true;
            }

            if (temp.left != null){
                queue.offer(temp.left);
            }

            if (temp.right != null){
                queue.offer(temp.right);
            }
        }

        return false;
    }

    // preorder traversal -> root é o primeiro item || abre no root e vai até chegar no limite da esquerda
    public List<Integer> preorderTraversal() {
        List<Integer> result = new ArrayList<>();
        result = preorderRecursive(root, result);
        return result;

    }

    private List<Integer> preorderRecursive(TreeNode node, List<Integer> result) {

        if(node != null) {
            result.add(node.value);
            preorderRecursive(node.left, result);
            preorderRecursive(node.right, result);
        }

        return result;
    }

    // inorder traversal -> root no meio || vai abrindo a esquerda até chegar no limite
    public List<Integer> inorderTraversal() {
        List<Integer> result = new ArrayList<>();
        result = inorderRecursive(root, result);
        return result;

    }

    private List<Integer> inorderRecursive(TreeNode node, List<Integer> result) {

        if(node != null) {
            inorderRecursive(node.left, result);
            result.add(node.value);
            inorderRecursive(node.right, result);
        }

        return result;
    }

    // postorder traversal -> root é o ultimo item || esquerda, depois direita, depois o nó
    public List<Integer> postorderTraversal() {
        List<Integer> result = new ArrayList<>();
        return postorderRecursive(root, result);
    }

    private List<Integer> postorderRecursive(TreeNode node, List<Integer> result) {

        if(node != null) {
            postorderRecursive(node.left, result);
            postorderRecursive(node.right, result);
            result.add(node.value);
        }

        return result;
    }


}
