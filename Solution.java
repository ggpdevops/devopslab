import java.util.*;

public class Solution {
    
    public static int[][] solve(int[][] grid) {
        int h = grid.length, w = grid[0].length;
        int[][] out = new int[h][w];
        
        // Copy input grid
        for (int i = 0; i < h; i++) {
            out[i] = Arrays.copyOf(grid[i], w);
        }
        
        // Find the visit sequence from bottom row
        List<Integer> visitSequence = new ArrayList<>();
        for (int i = h - 3; i < h; i++) {
            for (int j = 0; j < w; j++) {
                if (grid[i][j] > 1) {
                    visitSequence.add(grid[i][j]);
                }
            }
            if (!visitSequence.isEmpty()) break;
        }
        
        // Find all building blocks (exclude bottom row markers)
        Map<Integer, List<int[]>> buildingBlocks = findBuildingBlocks(grid, h, w);
        
        // Create paths based on visit sequence
        createPaths(out, grid, visitSequence, buildingBlocks, h, w);
        
        return out;
    }
    
    private static Map<Integer, List<int[]>> findBuildingBlocks(int[][] grid, int h, int w) {
        Map<Integer, List<int[]>> blocks = new HashMap<>();
        Set<String> processed = new HashSet<>();
        
        for (int i = 0; i < h - 2; i++) { // Exclude bottom 2 rows
            for (int j = 0; j < w; j++) {
                if (grid[i][j] > 1 && !processed.contains(i + "," + j)) {
                    int buildingType = grid[i][j];
                    
                    // Find the bounding box of this building block
                    int minR = i, maxR = i, minC = j, maxC = j;
                    
                    // Find all connected cells of the same building type
                    Queue<int[]> queue = new LinkedList<>();
                    Set<String> visited = new HashSet<>();
                    queue.add(new int[]{i, j});
                    visited.add(i + "," + j);
                    
                    while (!queue.isEmpty()) {
                        int[] curr = queue.poll();
                        int r = curr[0], c = curr[1];
                        
                        minR = Math.min(minR, r);
                        maxR = Math.max(maxR, r);
                        minC = Math.min(minC, c);
                        maxC = Math.max(maxC, c);
                        
                        // Check 4 directions
                        int[][] dirs = {{-1,0}, {1,0}, {0,-1}, {0,1}};
                        for (int[] dir : dirs) {
                            int nr = r + dir[0], nc = c + dir[1];
                            String key = nr + "," + nc;
                            
                            if (nr >= 0 && nr < h - 2 && nc >= 0 && nc < w && 
                                !visited.contains(key) && grid[nr][nc] == buildingType) {
                                queue.add(new int[]{nr, nc});
                                visited.add(key);
                            }
                        }
                    }
                    
                    // Mark all cells in this block as processed
                    for (String key : visited) {
                        processed.add(key);
                    }
                    
                    // Store the bounding box
                    if (!blocks.containsKey(buildingType)) {
                        blocks.put(buildingType, new ArrayList<>());
                    }
                    blocks.get(buildingType).add(new int[]{minR, minC, maxR, maxC});
                }
            }
        }
        
        return blocks;
    }
    
    private static void createPaths(int[][] out, int[][] grid, List<Integer> visitSequence,
                                   Map<Integer, List<int[]>> buildingBlocks, int h, int w) {
        
        // Create connections based on visit sequence
        for (int i = 0; i < visitSequence.size(); i++) {
            int currentBuilding = visitSequence.get(i);
            
            if (!buildingBlocks.containsKey(currentBuilding)) continue;
            
            // Find the next different building in sequence
            Integer nextBuilding = null;
            for (int j = i + 1; j < visitSequence.size(); j++) {
                if (!visitSequence.get(j).equals(currentBuilding) && buildingBlocks.containsKey(visitSequence.get(j))) {
                    nextBuilding = visitSequence.get(j);
                    break;
                }
            }
            
            // For each block of current building
            for (int[] currentBlock : buildingBlocks.get(currentBuilding)) {
                // Create horizontal connection to next building
                if (nextBuilding != null) {
                    createHorizontalConnection(out, grid, currentBuilding, nextBuilding, currentBlock, buildingBlocks, h, w);
                }
                
                // Create vertical connections based on building location and patterns
                createVerticalConnections(out, grid, currentBuilding, currentBlock, h, w);
            }
        }
    }
    
    private static void createHorizontalConnection(int[][] out, int[][] grid, int building1, int building2,
                                                 int[] block1, Map<Integer, List<int[]>> buildingBlocks, int h, int w) {
        
        // Find the closest block of building2
        int[] closestBlock2 = null;
        int minDistance = Integer.MAX_VALUE;
        
        for (int[] block2 : buildingBlocks.get(building2)) {
            int distance = Math.abs((block1[0] + block1[2])/2 - (block2[0] + block2[2])/2);
            if (distance < minDistance) {
                minDistance = distance;
                closestBlock2 = block2;
            }
        }
        
        if (closestBlock2 == null) return;
        
        // Check if they are on similar row levels
        int centerRow1 = (block1[0] + block1[2]) / 2;
        int centerRow2 = (closestBlock2[0] + closestBlock2[2]) / 2;
        
        if (Math.abs(centerRow1 - centerRow2) <= 3) {
            int row = centerRow1;
            
            // Determine direction and range
            int startCol, endCol;
            if (block1[3] < closestBlock2[1]) {
                // Building1 is to the left, extend right
                startCol = block1[3] + 1;
                endCol = closestBlock2[1] - 1;
            } else {
                // Building1 is to the right, extend left
                startCol = closestBlock2[3] + 1;
                endCol = block1[1] - 1;
            }
            
            // Fill the gap
            for (int c = startCol; c <= endCol; c++) {
                if (c >= 0 && c < w && grid[row][c] == 0) {
                    out[row][c] = building1;
                    if (row + 1 <= block1[2] && grid[row + 1][c] == 0) {
                        out[row + 1][c] = building1;
                    }
                }
            }
        }
    }
    
    private static void createVerticalConnections(int[][] out, int[][] grid, int buildingType,
                                                int[] block, int h, int w) {
        
        // Create vertical connections for buildings that extend downward to fill gaps
        int leftCol = block[1];
        int rightCol = block[3];
        int blockEndRow = block[2];
        
        // Look for gaps between this building and the next structure level
        for (int r = blockEndRow + 1; r < h - 1; r++) {
            // Check if this is an empty row (no structures)
            boolean isEmpty = true;
            for (int c = 0; c < w; c++) {
                if (grid[r][c] == 1) {
                    isEmpty = false;
                    break;
                }
            }
            
            if (isEmpty) {
                // Check if there's a structure level below this empty row
                boolean hasStructureBelow = false;
                for (int r2 = r + 1; r2 < h - 1; r2++) {
                    for (int c = 0; c < w; c++) {
                        if (grid[r2][c] == 1) {
                            hasStructureBelow = true;
                            break;
                        }
                    }
                    if (hasStructureBelow) break;
                }
                
                // Fill building's columns if there's structure below
                if (hasStructureBelow) {
                    for (int c = leftCol; c <= rightCol; c++) {
                        if (grid[r][c] == 0) {
                            out[r][c] = buildingType;
                        }
                    }
                }
            }
        }
    }
}