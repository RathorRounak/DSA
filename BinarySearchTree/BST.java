package BinarySearchTree;
class Node{
    int data;
    Node left;
    Node right;
    Node(int data){
        this.data = data;
    }
}

public class BST {
    static Node insert(Node root , int data){

        if(root == null){
            return new Node(data);
        }
        if(root.data > data){
            root.left = insert(root.left, data);
        }
        else if(root.data < data) {
            root.right = insert(root.right, data);
        }
        return root;
    }
    static boolean search(Node root, int data){
        if(root == null){
            return false;
        }
        if(root.data == data){
            return true;
        }
        if(root.data > data){
           return search(root.left,data);
        }
        else{
           return search(root.right,data);
        }
    }

    static Node delete(Node root , int data){
        if(root == null){
            return null;
        }
        if(root.data > data){
            root.left = delete(root.left , data);
        }
        else if(root.data < data){
            root.right = delete(root.right , data);
        }
        else{
            if(root.left == null && root.right == null){
                return null;
            }
            else if (root.left == null) {
                return root.right;
            }
            else if (root.right  == null){
                return root.left;
            }
            else{
                Node successor = findMin(root.right);

                root.data = successor.data;

                root.right = delete(root.right, successor.data);

            }
        }
        return root ;
    }

    static Node findMin(Node root){

        while(root.left != null){
            root = root.left;
        }

        return root;
    }
}
