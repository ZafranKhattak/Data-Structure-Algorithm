class Node {
    int data;
    Node left, right;

    public Node(int data) {
        this.data = data;
        this.left = null;
        this.right = null;
    }
}

// ====================== BINRAY SEARCH TREE CLASS ======================

class BinarySearchTree {
    Node root;
    int size;

    public BinarySearchTree() {
        this.size = 0;
        this.root = null;
    }

    // ====================== INSERT VALUE METHOD ======================
    void insert(int value) {
        root = insertRecursive(root, value);
        size++;
    }

    // ====================== CALL INSERTRECURSIVE METHOD ======================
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
    // ======================= SEARCH SPECIFIC VALUE ==============
    boolean search(int value)
    {
        return searchRecursive(root , value);
    }

    // ======================= RECURSIVE SEARCH METHOD ============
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
        root = deleteRecuriveMethod(root , value);
        if(root !=null || size > 0)
        {
            size--;
        }
    }
    // ======================= DELETERECURSIVEMETHOD ==============
    Node deleteRecuriveMethod(Node node , int value)
    {
        if(value > node.data)
        {
            root.right = deleteRecuriveMethod(node.right, value);
        }
        else if(value < node.data)
        {
            root.left = deleteRecuriveMethod(node.left, value);
        }
        else 
        {
            // ==================== IF ONE OR NO CHILD ============

            if(node.left == null)
            {
                return node.right;
            }
            else if(node.right == null)
            {
                return node.left;
            }

            // =================== IF TWO CHILD ==============

            Node successor = findMinValue(node.right);
            node.data = successor.data;
            node.right = deleteRecuriveMethod(node.right, successor.data);
        }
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
}

        // =========================== MAIN CLASS =====================
    
class Main{
    public static void main(String argsg[])
    {
        BinarySearchTree tree = new BinarySearchTree();
        tree.insert(30);
        tree.insert(25);
        tree.insert(35);
        tree.insert(15);
        tree.insert(20);
        tree.insert(40);
        tree.insert(33);

        // ====================== FIND MAX ================
        System.out.println("MAXIMUM VALUE IS: " + tree.findMax());

        // ====================== FIND MIN ================
        System.out.println("MINIMUM VALUE IS: " + tree.findMin());

        // ====================== SEARCH VALUE =============
        System.out.println("Value is: " + tree.search(20));
    } 
}