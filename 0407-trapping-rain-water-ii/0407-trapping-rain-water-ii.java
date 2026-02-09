

class Solution {
    public int trapRainWater(int[][] heightMap) {
        if (heightMap == null || heightMap.length == 0 || heightMap[0].length == 0)
            return 0;

        int m = heightMap.length;
        int n = heightMap[0].length;

        boolean[][] visited = new boolean[m][n];
        PriorityQueue<Cell> pq = new PriorityQueue<>(
                (a, b) -> a.height - b.height
        );

        // Step 1: Push all boundary cells
        for (int i = 0; i < m; i++) {
            pq.offer(new Cell(i, 0, heightMap[i][0]));
            pq.offer(new Cell(i, n - 1, heightMap[i][n - 1]));
            visited[i][0] = true;
            visited[i][n - 1] = true;
        }

        for (int j = 1; j < n - 1; j++) {
            pq.offer(new Cell(0, j, heightMap[0][j]));
            pq.offer(new Cell(m - 1, j, heightMap[m - 1][j]));
            visited[0][j] = true;
            visited[m - 1][j] = true;
        }

        int waterTrapped = 0;
        int[][] dirs = {{1,0},{-1,0},{0,1},{0,-1}};

        // Step 2: BFS using Min Heap
        while (!pq.isEmpty()) {
            Cell cell = pq.poll();

            for (int[] d : dirs) {
                int nr = cell.row + d[0];
                int nc = cell.col + d[1];

                if (nr < 0 || nc < 0 || nr >= m || nc >= n || visited[nr][nc])
                    continue;

                visited[nr][nc] = true;

                int neighborHeight = heightMap[nr][nc];
                waterTrapped += Math.max(0, cell.height - neighborHeight);

                pq.offer(new Cell(
                        nr,
                        nc,
                        Math.max(cell.height, neighborHeight)
                ));
            }
        }

        return waterTrapped;
    }
}

class Cell {
    int row, col, height;

    Cell(int r, int c, int h) {
        row = r;
        col = c;
        height = h;
    }
}