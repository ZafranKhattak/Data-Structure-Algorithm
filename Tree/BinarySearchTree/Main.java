class Node {
    int data;
    Node left, right;

    public Node(int data) {
        this.data = data;
        this.left = null;
        this.right = null;
    }
}

class BinarySearchTree {
    Node root;
    int size;

    public BinarySearchTree() {
        this.size = 0;
        this.root = null;
    }

    void insert(int value) {
        root = insertRecursive(root, value);
        size++;
    }
    Node insertRecursive(Node root, int value) {
        if (root == null) {
            return new Node(value);
        }

        if (value < root.data) {
            root.left = insertRecursive(root.left, value);
        } else if (value > root.data) {
            root.right = insertRecursive(root.right, value);
        }
        return root;
    }
  
    boolean search(int value)
    {
        return searchRecursive(root , value);
    }
    boolean searchRecursive(Node node , int value)
    {
        if(node == null)
        {
            return false;
        }

        if(value == node.data)
        {
            return true;
        }
        else if(value < node.data)
        {
            return searchRecursive(node.left, value);
        }
        else
        {
            return searchRecursive(node.right, value);
        }
        
    }
    // ======================= DELETE NODE =======================
    void delete(int value)
    {
        root = deleteRecursiveMethod(root , value);
        if(root !=null || size > 0)
        {
            size--;
        }
    }
    // ======================= DELETERECURSIVEMETHOD ==============
   
    Node deleteRecursiveMethod(Node node, int value) {
        if (node == null) {
            System.out.println("ERROR: Value not found!");
            return null;
        }
        
        if (value < node.data) {
            node.left = deleteRecursiveMethod(node.left, value);
        } else if (value > node.data) {
            node.right = deleteRecursiveMethod(node.right, value);
        } else {
            
            if (node.left == null) {
                return node.right;
            } else if (node.right == null) {
                return node.left;
            }

            Node successor = findMinValue(node.right);
            node.data = successor.data;

            node.right = deleteRecursiveMethod(node.right, successor.data);
        }
        
        return node;
    }

    // ======================= FIND MIN VALUE =====================
    Node findMinValue(Node node)
    {
        Node current = root;
        while(current.left !=null)
        {
            current = current.left;
        }
        return current;
    }
    // ======================= FIND MAX VALUE =====================
    public int findMax()
    {
        if(root == null)
        {
            System.out.print("Tree is Empty");
            return -1;
        }

        Node current = root;
        while(current.right !=null)
        {
            current = current.right;
        }

        return current.data;
    }
    // ======================= FIND Min VALUE =====================
    int findMin()
    {
         if(root == null)
        {
            System.out.print("Tree is Empty");
            return -1;
        }

        Node current = root;
        while(current.left !=null)
        {
            current = current.left;
        }

        return current.data;
    }

    // ======================== TRAVERSAL =============================
    // ======================== INORDER TRAVERSAL =====================

    void inorder()
    {
        System.out.println("IN-ORDER TRAVERSAL");

        inorderTraveralRecursive(root);
    }
    // ================== IN-ORDER TRAVERSAL===============
    void inorderTraveralRecursive(Node node)
    {
        if(node == null)
        {
            return ;
        }
        inorderTraveralRecursive(node.left);
        System.out.print(node.data + " ");
        inorderTraveralRecursive(node.right);

    }
    
    // ======================== POST-ORDER-TRAVERSAL ===================
    void postorder()
    {
        System.out.println("POST-ORDER-TRAVERSAL");
        postorderRecursiveTraversal(root);
    }
    void postorderRecursiveTraversal(Node node)
    {
        if(node == null)
        {
            return ;
        }

        postorderRecursiveTraversal(node.left);
        postorderRecursiveTraversal(node.right);
        System.out.print(node.data + " ");
    }

    // ======================== PRE-ORDER-TRAVERSAL ========================
    void preorder()
    {
        System.out.println("PRE-ORDER-TRAVERSAL");
        preorderTraversalRecursive(root);
    }
    void preorderTraversalRecursive(Node node){
        if(node == null)
        {
            return ;
        }

        System.out.print(node.data + " ");
        preorderTraversalRecursive(node.left);
        preorderTraversalRecursive(node.right);
    }
}

        // =========================== MAIN CLASS =====================
    
class Main{
    public static void main(String argsg[])
    {
        BinarySearchTree tree = new BinarySearchTree();
        tree.insert(50);  // ROOT
        tree.insert(30);  // Left 1
        tree.insert(70);  // Right 1
        tree.insert(20);  // Left1 k Left
        tree.insert(40);  // left1 k right
        tree.insert(60);  // Right 1 k left
        tree.insert(80);  // Right 1 k right 

        // ================= TRAVERSAL =====================
        tree.inorder();
        System.out.println();
        tree.postorder();
        System.out.println();
        tree.preorder();
        System.out.println();
        // ====================== FIND MAX ================
        System.out.println("MAXIMUM VALUE IS: " + tree.findMax());

        // ====================== FIND MIN ================
        System.out.println("MINIMUM VALUE IS: " + tree.findMin());

        // ====================== SEARCH VALUE =============
        System.out.println("Value is: " + tree.search(40));
        // ================ DELETE VALUE ======================
        tree.delete(30);

        tree.inorder();
        
    } 
}