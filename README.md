# Smart City Network Planner

## Project Description
A Java-based Smart City Network Planner that uses Data Structures and Algorithms to manage and analyze a city's road network.

## Technologies
- Java
- Eclipse IDE

## Project Modules

### 1. Location Directory
- Custom Hash Function
- Separate Chaining
- Search, Add and Delete Locations
- Display Hash Table, Collisions and Load Factor

### 2. City Map
- Adjacency List
- Adjacency Matrix
- Add and Remove Roads
- Count Locations and Roads
- Find Busiest Junction

### 3. Network Check
- BFS
- DFS
- Graph Connectivity
- Connected Components
- Fewest Roads Path

### 4. Fibre Network Planner
- Kruskal's Algorithm
- Prim's Algorithm
- Union-Find
- Custom Min-Heap
- Minimum Spanning Tree

### 5. Emergency Dispatch
- Nearest Hospital
- Dijkstra's Algorithm
- Shortest Route
- Road Closure and Route Recalculation

### 6. Fire Station Planner
- Floyd-Warshall Algorithm
- All-Pairs Shortest Distances
- Shortest Path
- Best Fire Station Location

## City Data
- 15 Locations
- 25 Roads
- Data file: `data/city.txt`

## City Graph

![City Graph](Screenshots/city_graph.png)

## Screenshots

### Module 1: Location Directory
![Location Directory](Screenshots/Module1_LocationDirectory.png)

### Module 2: City Map
![Adjacency List](Screenshots/Module2_AdjacencyList.png)

![Adjacency Matrix](Screenshots/Module2_AdjacencyMatrix.png)

### Module 3: Network Check
![BFS](Screenshots/Module3_BFS.png)

![DFS](Screenshots/Module3_DFS.png)

![Connectivity](Screenshots/Module3_Connectivity.png)

![Fewest Roads](Screenshots/Module3_FewestRoads.png)

### Module 4: Fibre Network Planner
![Kruskal 1](Screenshots/Module4_Kruskal_1.png)

![Kruskal 2](Screenshots/Module4_Kruskal_2.png)

![Prim](Screenshots/Module4_Prim.png)

### Module 5: Emergency Dispatch
![Nearest Hospital](Screenshots/Module5_NearestHospital.png)

![Shortest Route](Screenshots/Module5_ShortestRoute.png)

![Road Closure](Screenshots/Module5_RoadClosure.png)

### Module 6: Fire Station Planner
![Distance Table](Screenshots/Module6_DistanceTable.png)

![Shortest Path](Screenshots/Module6_ShortestPath.png)

![Fire Station Recommendation](Screenshots/Module6_FireStationRecommendation.png)

## How to Run
1. Open Eclipse IDE.
2. Import the SmartCityNetworkPlanner project.
3. Open the `smartcity` package.
4. Run `Main.java`.
5. Follow the console menu.

## Time Complexities

| Algorithm | Time Complexity |
|---|---|
| Hash Table Search | O(1) Average, O(V) Worst |
| BFS | O(V + E) |
| DFS | O(V + E) |
| Kruskal | O(E log E) |
| Prim | O(E log E) |
| Dijkstra | O(V²) |
| Floyd-Warshall | O(V³) |

## Project Structure
- `src/smartcity/` — Java source files
- `data/city.txt` — City network data
- `Screenshots/` — Module screenshots and city graph
- `.gitignore` — Ignored files
