import java.util.*;

public class Solution {
    
    public static int[][] solve(int[][] grid) {
        int h = grid.length, w = grid[0].length;
        int[][] out = new int[h][w];
        
        // Copy input grid
        for (int i = 0; i < h; i++) {
            out[i] = Arrays.copyOf(grid[i], w);
        }
        
        // Find the order sequence from the bottom rows
        List<Integer> visitOrder = findVisitOrder(grid);
        
        // Find building positions
        Map<Integer, List<int[]>> buildingPositions = findBuildingPositions(grid);
        
        // Create paths following the visit order
        createPaths(out, grid, visitOrder, buildingPositions, h, w);
        
        return out;
    }
    
    private static List<Integer> findVisitOrder(int[][] grid) {
        List<Integer> order = new ArrayList<>();
        int h = grid.length, w = grid[0].length;
        
        // Look at bottom rows to find the order sequence
        for (int i = h - 3; i < h; i++) { // Check last 3 rows
            for (int j = 0; j < w; j++) {
                if (grid[i][j] > 1) {
                    order.add(grid[i][j]);
                }
            }
            if (!order.isEmpty()) break; // Found the order row
        }
        
        return order;
    }
    
    private static Map<Integer, List<int[]>> findBuildingPositions(int[][] grid) {
        Map<Integer, List<int[]>> buildings = new HashMap<>();
        int h = grid.length, w = grid[0].length;
        
        for (int i = 0; i < h; i++) {
            for (int j = 0; j < w; j++) {
                if (grid[i][j] > 1) {
                    buildings.computeIfAbsent(grid[i][j], k -> new ArrayList<>()).add(new int[]{i, j});
                }
            }
        }
        
        return buildings;
    }
    
    private static void createPaths(int[][] out, int[][] grid, List<Integer> visitOrder, 
                                  Map<Integer, List<int[]>> buildingPositions, int h, int w) {
        
        // For each consecutive pair in visit order, create connections
        for (int i = 0; i < visitOrder.size() - 1; i++) {
            int currentBuilding = visitOrder.get(i);
            int nextBuilding = visitOrder.get(i + 1);
            
            connectBuildings(out, grid, currentBuilding, nextBuilding, buildingPositions, h, w);
        }
        
        // Create vertical connections from buildings to bottom
        for (int buildingType : buildingPositions.keySet()) {
            createVerticalConnections(out, grid, buildingType, buildingPositions, h, w);
        }
    }
    
    private static void connectBuildings(int[][] out, int[][] grid, int building1, int building2,
                                       Map<Integer, List<int[]>> buildingPositions, int h, int w) {
        
        // Find the main blocks (not the single positions in bottom row)
        List<int[]> pos1 = getBuildingBlocks(buildingPositions.get(building1));
        List<int[]> pos2 = getBuildingBlocks(buildingPositions.get(building2));
        
        if (pos1.isEmpty() || pos2.isEmpty()) return;
        
        // Get bounding boxes
        int[] bbox1 = getBoundingBox(pos1);
        int[] bbox2 = getBoundingBox(pos2);
        
        // Connect horizontally if they're on the same row level
        if (Math.abs(bbox1[0] - bbox2[0]) <= 2) { // Similar row levels
            int row = (bbox1[0] + bbox1[2]) / 2; // Middle row of first building
            int startCol = Math.min(bbox1[3], bbox2[1]);
            int endCol = Math.max(bbox1[1], bbox2[3]);
            
            // Fill horizontal connection
            for (int j = startCol; j <= endCol; j++) {
                if (grid[row][j] == 0) { // Only fill empty spaces
                    out[row][j] = building1; // Use the first building's number
                }
            }
        }
    }
    
    private static void createVerticalConnections(int[][] out, int[][] grid, int buildingType,
                                                Map<Integer, List<int[]>> buildingPositions, int h, int w) {
        
        List<int[]> positions = getBuildingBlocks(buildingPositions.get(buildingType));
        if (positions.isEmpty()) return;
        
        int[] bbox = getBoundingBox(positions);
        int centerCol = (bbox[1] + bbox[3]) / 2;
        
        // Connect downward from building
        for (int i = bbox[2] + 1; i < h - 1; i++) { // Stop before bottom row
            if (grid[i][centerCol] == 0) {
                out[i][centerCol] = buildingType;
            } else if (grid[i][centerCol] == 1) {
                break; // Hit a structure, stop
            }
        }
    }
    
    private static List<int[]> getBuildingBlocks(List<int[]> allPositions) {
        // Filter out single positions in bottom rows (those are order indicators)
        List<int[]> blocks = new ArrayList<>();
        
        for (int[] pos : allPositions) {
            // Check if this position is part of a larger block
            boolean isPartOfBlock = false;
            for (int[] other : allPositions) {
                if (other != pos && Math.abs(other[0] - pos[0]) <= 1 && Math.abs(other[1] - pos[1]) <= 1) {
                    isPartOfBlock = true;
                    break;
                }
            }
            if (isPartOfBlock) {
                blocks.add(pos);
            }
        }
        
        return blocks;
    }
    
    private static int[] getBoundingBox(List<int[]> positions) {
        if (positions.isEmpty()) return new int[]{0, 0, 0, 0};
        
        int minR = positions.get(0)[0], maxR = positions.get(0)[0];
        int minC = positions.get(0)[1], maxC = positions.get(0)[1];
        
        for (int[] pos : positions) {
            minR = Math.min(minR, pos[0]);
            maxR = Math.max(maxR, pos[0]);
            minC = Math.min(minC, pos[1]);
            maxC = Math.max(maxC, pos[1]);
        }
        
        return new int[]{minR, minC, maxR, maxC}; // minRow, minCol, maxRow, maxCol
    }
}