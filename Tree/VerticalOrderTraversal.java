import java.security.KeyStore.Entry;
import java.util.*;

public class VerticalOrderTraversal {
    static class Node {
        int data;
        Node right;
        Node left;

        public Node(int data) {
            this.data = data;
            left = right = null;
        }
    }

    static class Tuple {
        int row;
        int col;
        Node node;

        public Tuple(Node node, int row, int col) {
            this.node = node;
            this.row = row;
            this.col = col;

        }
    }

    Node root;

    public List<List<Integer>> verticalTraversal(Node root) {
        List<List<Integer>> ans = new ArrayList<>();
        if (root == null)
            return ans;
        Queue<Tuple> q = new LinkedList<>();
        TreeMap<Integer, TreeMap<Integer, PriorityQueue<Integer>>> map = new TreeMap<>();

        q.offer(new Tuple(root, 0, 0));

        while (!q.isEmpty()) {
            Tuple it = q.remove();
            int col = it.col;
            int row = it.row;
            Node node = it.node;

            if (!map.containsKey(col)) {
                map.put(col, new TreeMap<>());
            }

            if (!map.get(col).containsKey(row)) {
                map.get(col).put(row, new PriorityQueue<>());
            }

            map.get(col).get(row).offer(node.data);

            if (node.left != null) {
                q.offer(new Tuple(node.left, row + 1, col - 1));
            }

            if (node.right != null) {
                q.offer(new Tuple(node.right, row + 1, col + 1));
            }
        }

        for (TreeMap<Integer, PriorityQueue<Integer>> inner : map.values()) {
            ans.add(new ArrayList<>());
            for (PriorityQueue<Integer> nodes : inner.values()) {
                while (!nodes.isEmpty()) {
                    ans.get(ans.size() - 1).add(nodes.poll());
                }
            }
        }
        return ans;

    }
    
    static class Pair{
        int col;
        Node node;

        public Pair(int col,Node node){
            this.col = col;
            this.node = node;
        }
    }

    public List<Integer> topView(Node root){
        List<Integer> list = new ArrayList<>();

        if(root == null) return list;

        Queue<Pair> q  = new LinkedList<>();
        TreeMap<Integer,Integer> map = new TreeMap<>();

        q.offer(new Pair(0,root));

        while(!q.isEmpty()){
            int size = q.size();

            for(int i = 0; i < size;i++){
                Pair p = q.poll();
                int col = p.col;
                Node node = p.node;

                if(!map.containsKey(col)){
                    map.put(col,node.data);
                }

                if(node.left != null){
                    q.offer(new Pair(col - 1,node.left));
                }
                if(node.right != null){
                    q.offer(new Pair(col + 1,node.right));
                }
            }

        }

        map.forEach((key,value) -> list.add(value));
        
        return list;
    }

    public List<Integer> rightView(Node root){
        List<Integer> list = new ArrayList<>();

        if(root == null){
            return list;
        }

        Queue<Pair> q =new LinkedList<>();
        TreeMap<Integer,Integer> map = new TreeMap<>();

        q.offer(new Pair(0,root));

        while(!q.isEmpty()){
            int size = q.size();

            for(int i = 0 ; i < size ; i++){
                Pair p = q.poll();
                int level = p.col;
                Node node = p.node;

                if(!map.containsKey(level)){
                    map.put(level,node.data);
                }

                if(node.right != null){
                    q.offer(new Pair(level + 1, node.right));
                }
                if(node.left != null){
                    q.offer(new Pair(level + 1,node.left));
                }
            }
        }
        map.forEach((key,value) -> list.add(value));

        return list;
    }

    public List<Integer> bottomView(Node root){
        List<Integer> list = new ArrayList<>();

        if(root == null){
            return list;
        }

        Queue<Pair> q = new LinkedList<>();
        TreeMap<Integer,Integer> map = new TreeMap<>();

        q.offer(new Pair(0,root));

        while(!q.isEmpty()){
            int s = q.size();

            for(int i = 0;i < s;i++){
                Pair p = q.poll();
                int col = p.col;
                Node node = p.node;

                if(map.containsKey(col)){
                    map.put(col,node.data);
                }

                if(!map.containsKey(col)){
                    map.put(col,node.data);
                }

                if(node.left != null){
                    q.offer(new Pair(col - 1,node.left));
                }

                if(node.right != null){
                    q.offer(new Pair(col + 1,node.right));
                } 
                
            }
        }
        map.forEach((key,value) -> list.add(value));
        return list;
    }

    public int findBottomLeftValue(Node root) {
        if(root == null){
            return 0;
        }

        Queue<Pair> q = new LinkedList<>();
        TreeMap<Integer,Integer> map = new TreeMap<>();

        q.offer(new Pair(0,root));

        while(!q.isEmpty()){
            int s = q.size();

            for(int i = 0;i < s;i++){
                Pair p = q.poll();
                int level = p.col;
                Node node = p.node;


                if(!map.containsKey(level)){
                    map.put(level,node.data);
                }

                if(node.left != null){
                    q.offer(new Pair(level + 1,node.left));
                }

                if(node.right != null){
                    q.offer(new Pair(level + 1,node.right));
                } 
                
            }
        }
        int lastKey = map.lastKey();
        return map.get(lastKey);
    }

    public static void main(String[] a) {
        VerticalOrderTraversal tree = new VerticalOrderTraversal();

        tree.root = new Node(1);
        tree.root.left = new Node(2);
        tree.root.right = new Node(3);

        tree.root.left.left = new Node(4);
        tree.root.left.right = new Node(10);
        tree.root.right.right = new Node(10);
        tree.root.right.left = new Node(9);

        // tree.root.left.left.right = new Node(5);
        // tree.root.left.left.right.right = new Node(6);

        System.out.println(tree.findBottomLeftValue(tree.root));

    }
}
