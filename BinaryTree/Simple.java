package BinaryTree;

import java.util.*;

class Node{
    int data;
    Node left, right;
    Node(int data){
        this.data = data;
        this.left = this.right = null;
    }
}
public class Simple{
    static Node insert(Node root, int data){
        Node newNode = new Node(data);
        if(root == null){
            return newNode;
        }
        Queue<Node> q = new LinkedList<>();
        q.add(root);

        while(!q.isEmpty()){

            Node temp = q.poll();

            if(temp.left == null){
                temp.left = newNode;
                return root;
            }
            else{
                q.add(temp.left);
            }
            if(temp.right == null){
                temp.right = newNode;
                return root ;
            }
            else{
                q.add(temp.right);
            }

        }
        return root;
    }

     static void preOrder(Node root ){
        if(root == null){
            return;
        }
        System.out.print(root.data+ " ");
        preOrder(root.left);
        preOrder(root.right);
    }

     static void inOrder(Node root ){
        if(root == null){
            return;
        }
        inOrder(root.left);
        System.out.print(root.data+ " ");
        inOrder(root.right);
    }
     static void postOrder(Node root ){
        if(root == null){
            return;
        }
        postOrder(root.left);
        postOrder(root.right);
        System.out.print(root.data+ " ");
    }

    static boolean search(Node root , int data){
        if(root == null){
            return false;
        }
        if(root.data == data){
            return true;
        }
        return search(root.left, data) || search(root.right, data);
    }
    static int height(Node root){
        if(root == null){
            return 0;
        }
        int leftHeight = height(root.left);
        int rightHeight = height(root.right);

        return 1+ Math.max(leftHeight , rightHeight);
     }
     void levelOrder(Node root){
        if(root == null){
            return;
        }

        Queue<Node> q = new LinkedList<>();
        q.add(root);
        while(!q.isEmpty()){

            Node temp = q.poll();

            System.out.print(temp.data+ " ");

            if(temp.left != null){
                q.add(temp.left);
            }
            if(temp.right != null){
                q.add(temp.right);
            }
        }
     }

     int count(Node root){
        if(root == null){
            return 0;
        }
        int leftCount = count(root.left);
        int rightCount = count(root.right);

        return 1+leftCount+rightCount;
     }

     static void delete(Node root, int data){
        if(root == null){
            return;
        }
        Queue<Node> q = new LinkedList<>();
        q.add(root);
        Node temp = null;
        Node target = null;

        while(!q.isEmpty()){

            temp  = q.poll();

            if(temp.data == data){
                target = temp;
            }
            if(temp.left != null){
                q.add(temp.left);
            }
            if(temp.right != null){
                q.add(temp.right);
            }
        }

        if(target != null){
            int deepestData = temp.data;
            target.data = deepestData;
            deepestNode(root, temp);
        }
     }
     static void deepestNode(Node root, Node dNode){

        Queue<Node> q = new LinkedList<>();
        q.add(root);

        while(!q.isEmpty()){

            Node temp = q.poll();

            if(temp.right != null){

                if(temp.right == dNode){
                    temp.right = null;
                    return;
                }

                q.add(temp.right);

            }

            if(temp.left != null){

                if(temp.left == dNode){
                    temp.left = null;
                    return;
                }
                q.add(temp.left);
            }
        }
     }

    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        Node root = null;

        while (true) {

            System.out.println("1. Insert");
            System.out.println("2. Exit");
            System.out.println("3. PreOrder");
            System.out.println("4. InOrder");
            System.out.println("5. PostOrder");

            int choice = sc.nextInt();

            switch (choice) {

                case 1:
                    System.out.print("Enter number: ");
                    int data = sc.nextInt();

                    root = insert(root, data);
                    break;

                case 2:
                    System.out.println("Program Ended");
                    return;
                case 3:
                    preOrder(root);
                    System.out.println("");
                    break;
                case 4:
                    inOrder(root);
                    System.out.println("");
                    break;
                case 5:
                    postOrder(root);
                    System.out.println("");
                    break;
                default:
                    System.out.println("Invalid Choice");
            }
        }
    }
}