
package Graph.AdjancyGraphMatrix;

class Graph {
    int array[][];

    public Graph() {
        array = new int[5][5];
    }

    // ==================== EDGE METHOD ===================
    void addEdge(int source, int destination) {
        array[source][destination] = 1;
        array[destination][source] = 1;
    }

    // ======================= REMOVE METHOD ====================
    void removeEdge(int source, int destination) {
        array[source][destination] = 0;
        array[destination][source] = 0;
    }

    // ======================= DISPLAY ==========================
    void display() {
        for (int i = 0; i < 5; i++) {
            for (int j = 0; j < 5; j++) {
                System.out.print(array[i][j] + " ");
            }
            System.out.println();
        }
    }
}

// ==================== MAIN CLASS ====================
public class Main {
    public static void main(String[] args) {
        Graph grp = new Graph();

        grp.addEdge(0, 1);
        grp.addEdge(0, 2);
        grp.addEdge(1, 3);
        grp.addEdge(2, 3);
        grp.addEdge(3, 4);

        grp.display();
        grp.removeEdge(1, 3);
        System.out.println("After remove one Edge");
        grp.display();
    }
}
