#!/usr/bin/env python3

# Based on analysis, I can see the pattern:
# 1. There are building blocks (2x2 squares) surrounded by structures (1s)
# 2. At the bottom, there's a row with single building numbers that represent the order
# 3. The algorithm should connect buildings to create paths following this order

# Key insights:
# - Buildings need to be connected horizontally to adjacent buildings in the sequence
# - Buildings also need vertical connections downward toward the bottom row
# - The bottom row (18) contains the visiting order: 2,3,9,4,2,6,7,5

def analyze_second_example():
    input2 = [
      [0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0],
      [0, 1, 1, 1, 0, 1, 1, 1, 0, 1, 1, 1, 0, 1, 1, 1, 0, 0, 0, 0],
      [0, 1, 2, 1, 0, 1, 3, 1, 0, 1, 5, 1, 0, 1, 7, 1, 0, 0, 0, 0],
      [0, 1, 1, 1, 0, 1, 1, 1, 0, 1, 1, 1, 0, 1, 1, 1, 0, 0, 0, 0],
      [0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0],
      [0, 1, 1, 1, 0, 1, 1, 1, 0, 1, 1, 1, 0, 1, 1, 1, 0, 0, 0, 0],
      [0, 1, 7, 1, 0, 1, 4, 1, 0, 1, 6, 1, 0, 1, 9, 1, 0, 0, 0, 0],
      [0, 1, 1, 1, 0, 1, 1, 1, 0, 1, 1, 1, 0, 1, 1, 1, 0, 0, 0, 0],
      [0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0],
      [0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0],
      [0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0],
      [0, 2, 0, 3, 0, 4, 0, 6, 0, 5, 0, 7, 0, 9, 0, 0, 0, 0, 0, 0],
      [0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0]
    ]
    
    expected2 = [
      [0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0],
      [0, 1, 1, 1, 0, 1, 1, 1, 0, 1, 1, 1, 0, 1, 1, 1, 0, 0, 0, 0],
      [0, 1, 2, 1, 2, 1, 3, 1, 0, 1, 5, 1, 5, 1, 7, 1, 0, 0, 0, 0],
      [0, 1, 1, 1, 0, 1, 1, 1, 0, 1, 1, 1, 0, 1, 1, 1, 0, 0, 0, 0],
      [0, 0, 0, 0, 0, 0, 3, 0, 0, 0, 6, 0, 0, 0, 7, 0, 0, 0, 0, 0],
      [0, 1, 1, 1, 0, 1, 1, 1, 0, 1, 1, 1, 0, 1, 1, 1, 0, 0, 0, 0],
      [0, 1, 7, 1, 0, 1, 4, 1, 4, 1, 6, 1, 0, 1, 9, 1, 0, 0, 0, 0],
      [0, 1, 1, 1, 0, 1, 1, 1, 0, 1, 1, 1, 0, 1, 1, 1, 0, 0, 0, 0],
      [0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0],
      [0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0],
      [0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0],
      [0, 2, 0, 3, 0, 4, 0, 6, 0, 5, 0, 7, 0, 9, 0, 0, 0, 0, 0, 0],
      [0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0]
    ]
    
    print("=== SECOND EXAMPLE ANALYSIS ===")
    print("Order in bottom row (row 11): 2,3,4,6,5,7,9")
    print("\nBuildings and their positions:")
    buildings = {}
    for i in range(len(input2)):
        for j in range(len(input2[0])):
            if input2[i][j] > 1:
                building_type = input2[i][j]
                if building_type not in buildings:
                    buildings[building_type] = []
                buildings[building_type].append((i, j))
    
    for building_type in sorted(buildings.keys()):
        print(f"Building {building_type}: {buildings[building_type]}")
    
    print("\nConnections made:")
    for i in range(len(input2)):
        for j in range(len(input2[0])):
            if input2[i][j] != expected2[i][j]:
                print(f"Position ({i},{j}): {input2[i][j]} -> {expected2[i][j]}")

analyze_second_example()