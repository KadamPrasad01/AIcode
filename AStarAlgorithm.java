import java.util.*;

// Node class
class Node implements Comparable<Node> {

    int x, y;          // Position
    int g;             // Cost from start
    int h;             // Heuristic cost
    int f;             // Total cost

    Node parent;

    Node(int x, int y, int g, int h, Node parent) {
        this.x = x;
        this.y = y;
        this.g = g;
        this.h = h;
        this.f = g + h;
        this.parent = parent;
    }

    // Compare nodes based on f value
    public int compareTo(Node other) {
        return this.f - other.f;
    }
}

public class AStarAlgorithm {

    // Directions: up, down, left, right
    static int[] dx = {-1, 1, 0, 0};
    static int[] dy = {0, 0, -1, 1};

    // Heuristic Function (Manhattan Distance)
    static int heuristic(int x, int y, int goalX, int goalY) {
        return Math.abs(x - goalX) + Math.abs(y - goalY);
    }

    // A* Algorithm
    static void aStar(int[][] grid,
                      int startX, int startY,
                      int goalX, int goalY) {

        int rows = grid.length;
        int cols = grid[0].length;

        boolean[][] visited = new boolean[rows][cols];

        PriorityQueue<Node> openList = new PriorityQueue<>();

        Node start = new Node(
                startX,
                startY,
                0,
                heuristic(startX, startY, goalX, goalY),
                null
        );

        openList.offer(start);

        while (!openList.isEmpty()) {

            Node current = openList.poll();

            int x = current.x;
            int y = current.y;

            // Goal reached
            if (x == goalX && y == goalY) {

                System.out.println("Path Found:\n");

                printPath(current);
                return;
            }

            visited[x][y] = true;

            // Explore neighbors
            for (int i = 0; i < 4; i++) {

                int newX = x + dx[i];
                int newY = y + dy[i];

                // Check boundaries
                if (newX >= 0 && newY >= 0 &&
                    newX < rows && newY < cols &&
                    grid[newX][newY] == 0 &&
                    !visited[newX][newY]) {

                    int g = current.g + 1;

                    int h = heuristic(newX, newY, goalX, goalY);

                    Node neighbor = new Node(
                            newX,
                            newY,
                            g,
                            h,
                            current
                    );

                    openList.offer(neighbor);
                }
            }
        }

        System.out.println("No Path Found");
    }

    // Print final path
    static void printPath(Node node) {

        List<String> path = new ArrayList<>();

        while (node != null) {
            path.add("(" + node.x + "," + node.y + ")");
            node = node.parent;
        }

        Collections.reverse(path);

        for (String p : path) {
            System.out.println(p);
        }
    }

    public static void main(String[] args) {

        /*
           0 = free path
           1 = obstacle
        */

        int[][] grid = {

                {0, 0, 0, 0},
                {1, 1, 0, 1},
                {0, 0, 0, 0},
                {0, 1, 1, 0}
        };

        int startX = 0;
        int startY = 0;

        int goalX = 3;
        int goalY = 3;

        aStar(grid, startX, startY, goalX, goalY);
    }
}