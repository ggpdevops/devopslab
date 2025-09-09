#!/usr/bin/env python3

def analyze_pattern_detailed():
    # First example
    input1 = [
      [0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0],
      [0, 1, 1, 1, 1, 0, 0, 1, 1, 1, 1, 0, 0, 0, 1, 1, 1, 1, 0, 0],
      [0, 1, 2, 2, 1, 0, 0, 1, 5, 5, 1, 0, 0, 0, 1, 7, 7, 1, 0, 0],
      [0, 1, 2, 2, 1, 0, 0, 1, 5, 5, 1, 0, 0, 0, 1, 7, 7, 1, 0, 0],
      [0, 1, 1, 1, 1, 0, 0, 1, 1, 1, 1, 0, 0, 0, 1, 1, 1, 1, 0, 0],
      [0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0],
      [0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0],
      [0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0],
      [0, 1, 1, 1, 1, 0, 0, 1, 1, 1, 1, 0, 0, 0, 1, 1, 1, 1, 0, 0],
      [0, 1, 3, 3, 1, 0, 0, 1, 9, 9, 1, 0, 0, 0, 1, 6, 6, 1, 0, 0],
      [0, 1, 3, 3, 1, 0, 0, 1, 9, 9, 1, 0, 0, 0, 1, 6, 6, 1, 0, 0],
      [0, 1, 1, 1, 1, 0, 0, 1, 1, 1, 1, 0, 0, 0, 1, 1, 1, 1, 0, 0],
      [0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0],
      [0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 0, 0, 0, 1, 1, 1, 1, 0, 0],
      [0, 0, 0, 0, 0, 0, 0, 1, 4, 4, 1, 0, 0, 0, 1, 2, 2, 1, 0, 0],
      [0, 0, 0, 0, 0, 0, 0, 1, 4, 4, 1, 0, 0, 0, 1, 2, 2, 1, 0, 0],
      [0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 0, 0, 0, 1, 1, 1, 1, 0, 0],
      [0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0],
      [0, 2, 0, 3, 0, 9, 0, 4, 0, 2, 0, 6, 0, 7, 0, 5, 0, 0, 0, 0],
      [0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0]
    ]
    
    expected1 = [
      [0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0],
      [0, 1, 1, 1, 1, 0, 0, 1, 1, 1, 1, 0, 0, 0, 1, 1, 1, 1, 0, 0],
      [0, 1, 2, 2, 1, 0, 0, 1, 5, 5, 1, 7, 7, 7, 1, 7, 7, 1, 0, 0],
      [0, 1, 2, 2, 1, 0, 0, 1, 5, 5, 1, 7, 7, 7, 1, 7, 7, 1, 0, 0],
      [0, 1, 1, 1, 1, 0, 0, 1, 1, 1, 1, 0, 0, 0, 1, 1, 1, 1, 0, 0],
      [0, 0, 2, 2, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 6, 6, 0, 0, 0],
      [0, 0, 2, 2, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 6, 6, 0, 0, 0],
      [0, 0, 2, 2, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 6, 6, 0, 0, 0],
      [0, 1, 1, 1, 1, 0, 0, 1, 1, 1, 1, 0, 0, 0, 1, 1, 1, 1, 0, 0],
      [0, 1, 3, 3, 1, 3, 3, 1, 9, 9, 1, 0, 0, 0, 1, 6, 6, 1, 0, 0],
      [0, 1, 3, 3, 1, 3, 3, 1, 9, 9, 1, 0, 0, 0, 1, 6, 6, 1, 0, 0],
      [0, 1, 1, 1, 1, 0, 0, 1, 1, 1, 1, 0, 0, 0, 1, 1, 1, 1, 0, 0],
      [0, 0, 0, 0, 0, 0, 0, 0, 9, 9, 0, 0, 0, 0, 0, 2, 2, 0, 0, 0],
      [0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 0, 0, 0, 1, 1, 1, 1, 0, 0],
      [0, 0, 0, 0, 0, 0, 0, 1, 4, 4, 1, 4, 4, 4, 1, 2, 2, 1, 0, 0],
      [0, 0, 0, 0, 0, 0, 0, 1, 4, 4, 1, 4, 4, 4, 1, 2, 2, 1, 0, 0],
      [0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 0, 0, 0, 1, 1, 1, 1, 0, 0],
      [0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0],
      [0, 2, 0, 3, 0, 9, 0, 4, 0, 2, 0, 6, 0, 7, 0, 5, 0, 0, 0, 0],
      [0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0]
    ]
    
    print("=== DETAILED PATTERN ANALYSIS ===")
    print("\nOrder in row 18: 2(col 1) -> 3(col 3) -> 9(col 5) -> 4(col 7) -> 2(col 9) -> 6(col 11) -> 7(col 13) -> 5(col 15)")
    
    # Find building blocks (not single cells)
    building_blocks = {}
    for i in range(len(input1)):
        for j in range(len(input1[0])):
            if input1[i][j] > 1:
                # Check if this is part of a 2x2 block
                building_type = input1[i][j]
                if i < 17:  # Not in bottom rows
                    # Check if it's surrounded by structures or is part of a block
                    neighbors = []
                    for di in [-1, 0, 1]:
                        for dj in [-1, 0, 1]:
                            ni, nj = i + di, j + dj
                            if 0 <= ni < len(input1) and 0 <= nj < len(input1[0]):
                                neighbors.append(input1[ni][nj])
                    
                    if 1 in neighbors or building_type in neighbors:  # Has structure or same building nearby
                        if building_type not in building_blocks:
                            building_blocks[building_type] = []
                        building_blocks[building_type].append((i, j))
    
    print("\nBuilding blocks (excluding bottom row markers):")
    for building_type in sorted(building_blocks.keys()):
        positions = building_blocks[building_type]
        if positions:
            min_r = min(pos[0] for pos in positions)
            max_r = max(pos[0] for pos in positions)
            min_c = min(pos[1] for pos in positions)
            max_c = max(pos[1] for pos in positions)
            print(f"Building {building_type}: rows {min_r}-{max_r}, cols {min_c}-{max_c}, positions: {positions}")
    
    print("\nConnections analysis:")
    
    # Analyze horizontal connections
    print("\nHorizontal connections (between buildings in same row):")
    # Building 7 connects to gap between 5 and 7 (cols 11-13)
    print("- Building 7 extends from col 15-16 to fill cols 11-13 (connecting to building 5 area)")
    
    # Building 3 connects to gap (cols 5-6) 
    print("- Building 3 extends from col 2-3 to fill cols 5-6 (connecting toward building 9)")
    
    # Building 4 connects to gap (cols 11-13)
    print("- Building 4 extends from col 8-9 to fill cols 11-13 (connecting toward building 2)")
    
    print("\nVertical connections (buildings extending down):")
    print("- Building 2 extends down from rows 2-3 to rows 5-7 (cols 2-3)")
    print("- Building 6 extends down from rows 9-10 to rows 5-7 (cols 15-16)")  
    print("- Building 9 extends down from rows 9-10 to row 12 (cols 8-9)")
    print("- Building 2 extends down from rows 14-15 to row 12 (cols 15-16)")

analyze_pattern_detailed()