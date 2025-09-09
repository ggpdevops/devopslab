import java.util.*;

public class TestAllExamples {
    
    public static void main(String[] args) {
        // Test Example 2
        System.out.println("=== TESTING EXAMPLE 2 ===");
        int[][] input2 = {
          {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0},
          {0, 1, 1, 1, 0, 1, 1, 1, 0, 1, 1, 1, 0, 1, 1, 1, 0, 0, 0, 0},
          {0, 1, 2, 1, 0, 1, 3, 1, 0, 1, 5, 1, 0, 1, 7, 1, 0, 0, 0, 0},
          {0, 1, 1, 1, 0, 1, 1, 1, 0, 1, 1, 1, 0, 1, 1, 1, 0, 0, 0, 0},
          {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0},
          {0, 1, 1, 1, 0, 1, 1, 1, 0, 1, 1, 1, 0, 1, 1, 1, 0, 0, 0, 0},
          {0, 1, 7, 1, 0, 1, 4, 1, 0, 1, 6, 1, 0, 1, 9, 1, 0, 0, 0, 0},
          {0, 1, 1, 1, 0, 1, 1, 1, 0, 1, 1, 1, 0, 1, 1, 1, 0, 0, 0, 0},
          {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0},
          {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0},
          {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0},
          {0, 2, 0, 3, 0, 4, 0, 6, 0, 5, 0, 7, 0, 9, 0, 0, 0, 0, 0, 0},
          {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0}
        };
        
        int[][] expected2 = {
          {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0},
          {0, 1, 1, 1, 0, 1, 1, 1, 0, 1, 1, 1, 0, 1, 1, 1, 0, 0, 0, 0},
          {0, 1, 2, 1, 2, 1, 3, 1, 0, 1, 5, 1, 5, 1, 7, 1, 0, 0, 0, 0},
          {0, 1, 1, 1, 0, 1, 1, 1, 0, 1, 1, 1, 0, 1, 1, 1, 0, 0, 0, 0},
          {0, 0, 0, 0, 0, 0, 3, 0, 0, 0, 6, 0, 0, 0, 7, 0, 0, 0, 0, 0},
          {0, 1, 1, 1, 0, 1, 1, 1, 0, 1, 1, 1, 0, 1, 1, 1, 0, 0, 0, 0},
          {0, 1, 7, 1, 0, 1, 4, 1, 4, 1, 6, 1, 0, 1, 9, 1, 0, 0, 0, 0},
          {0, 1, 1, 1, 0, 1, 1, 1, 0, 1, 1, 1, 0, 1, 1, 1, 0, 0, 0, 0},
          {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0},
          {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0},
          {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0},
          {0, 2, 0, 3, 0, 4, 0, 6, 0, 5, 0, 7, 0, 9, 0, 0, 0, 0, 0, 0},
          {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0}
        };
        
        int[][] result2 = Solution.solve(input2);
        
        boolean matches = true;
        for (int i = 0; i < expected2.length; i++) {
            for (int j = 0; j < expected2[i].length; j++) {
                if (result2[i][j] != expected2[i][j]) {
                    matches = false;
                    System.out.println("Mismatch at (" + i + "," + j + "): got " + result2[i][j] + ", expected " + expected2[i][j]);
                }
            }
        }
        
        if (matches) {
            System.out.println("✅ Example 2 PASSED!");
        } else {
            System.out.println("❌ Example 2 FAILED!");
            System.out.println("Result:");
            printGrid(result2);
            System.out.println("Expected:");
            printGrid(expected2);
        }
    }
    
    private static void printGrid(int[][] grid) {
        for (int i = 0; i < grid.length; i++) {
            System.out.print("[");
            for (int j = 0; j < grid[i].length; j++) {
                System.out.print(grid[i][j]);
                if (j < grid[i].length - 1) System.out.print(",");
            }
            System.out.print("]");
            if (i < grid.length - 1) System.out.print(",");
            System.out.println();
        }
    }
}