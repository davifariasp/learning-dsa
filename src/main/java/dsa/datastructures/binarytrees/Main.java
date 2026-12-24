package dsa.datastructures.binarytrees;

public class Main {
    public static void main(String[] args) {
        BinaryTree bt = new BinaryTree();

        bt.insert(5);
        bt.insert(3);
        bt.insert(1);
        bt.insert(10);
        bt.insert(7);
        bt.insert(15);

//                 5
//                / \
//               3  10
//              /  /  \
//             1  7   15

        System.out.println("Search 4: " + bt.search(4));
        System.out.println("Search 6: " + bt.search(7));


        System.out.println("Preorder: " + bt.preorderTraversal());
        System.out.println("Inorder: " + bt.inorderTraversal());
        System.out.println("Postorder: " + bt.postorderTraversal());

        System.out.println("DFS 4: " + bt.dfs(4));
        System.out.println("DFS 7: " + bt.dfs(7));

        System.out.println("BFS 15: " + bt.bfs(15));
    }
}
