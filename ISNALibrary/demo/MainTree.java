package demo;

import tree.IsnaBinaryTree;

public class MainTree {

    public static void main(String[] args) {
        IsnaBinaryTree<Integer> tree = new IsnaBinaryTree<>();
        for (int v : new int[]{50, 30, 70, 20, 40, 60, 80}) {
            tree.insert(v);
        }
        System.out.println("Inorder   : " + tree.inorder());
        System.out.println("Preorder  : " + tree.preorder());
        System.out.println("Postorder : " + tree.postorder());
        System.out.println("Cari 40   : " + tree.contains(40));
        System.out.println("Cari 45   : " + tree.contains(45));

        tree.delete(30);
        System.out.println("Setelah hapus 30: " + tree.inorder());
        System.out.println("Min: " + tree.min() + ", Max: " + tree.max());
    }
}