public class CeilingInBST {

    static class Node {
        int data;
        Node right;
        Node left;

        public Node(int data) {
            this.data = data;
            left = right = null;
        }
    }

    Node root;

    static int findCeil(Node root, int key) {
        int ceil = -1;
        if (root == null) {
            return ceil;
        }
        if (root.data == key) {
            return key;
        }

        while (root != null) {
            if (root.data >= key) {
                ceil = root.data;
                root = root.left;
            } else {
                root = root.right;
            }
        }

        return ceil;
    }

    static int findFloor(Node root,int key){
        int floor = -1;

        while(root != null){
            if(root.data  == key){
                floor = root.data;
                return floor;
            }
            if(root.data <= key){
                floor = root.data; 
                root = root.right;  
            }else{
                root = root.left;
            }
        }
        return floor;
    }

    public static Node insertNode(Node root,int key){
        if(root == null){
            return new Node(key);
        }

        Node curr = root;

        while(true){
            if(curr.data < key){
                if(curr.right != null){
                    curr = curr.right;
                }else{
                    curr.right = new Node(key);
                    break;
                }
            }else{
                
                if(curr.left != null){
                    curr = curr.left;
                }else{
                    curr.left = new Node(key);
                    break;
                }
            }
        }
        return root;
    }

    static void inOrder(Node node){
        if(node == null){
            return;
        }

        inOrder(node.left);
        System.out.print(node.data + " ");
        inOrder(node.right);
    }

    public static void main(String[] a) {
        CeilingInBST tree = new CeilingInBST();

        tree.root = new Node(10);
        tree.root.left = new Node(5);
        tree.root.right = new Node(13);

        tree.root.left.left = new Node(3);
        tree.root.left.right = new Node(6);
        tree.root.right.right = new Node(14);
        tree.root.right.left = new Node(11);

        
        tree.root.left.left.left = new Node(2);
        tree.root.left.left.right = new Node(4);
        tree.root.left.right.right = new Node(9);

        // System.out.println(findCeil(tree.root, 8));
        // System.out.println(findFloor(tree.root, 9 ));
        System.out.println(insertNode(tree.root,1 ));
        // System.out.println(tree.root.right.right.right.data);
        inOrder(tree.root);
        

    }

}