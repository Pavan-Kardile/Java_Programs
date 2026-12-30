public class NumberOfIslands {
    public static int count(char[][] grid) {
        if (grid.length == 0) {
            return 0;
        }

        int islands = 0;
        for (int row = 0; row < grid.length; row++) {
            for (int column = 0; column < grid[0].length; column++) {
                if (grid[row][column] == '1') {
                    islands++;
                    removeIsland(grid, row, column);
                }
            }
        }
        return islands;
    }

    private static void removeIsland(char[][] grid, int row, int column) {
        if (row < 0 || row >= grid.length
                || column < 0 || column >= grid[0].length
                || grid[row][column] == '0') {
            return;
        }

        grid[row][column] = '0';
        removeIsland(grid, row - 1, column);
        removeIsland(grid, row + 1, column);
        removeIsland(grid, row, column - 1);
        removeIsland(grid, row, column + 1);
    }

    public static void main(String[] args) {
        char[][] grid = {
            { '1', '1', '0', '0' },
            { '1', '0', '0', '1' },
            { '0', '0', '1', '1' }
        };
        System.out.println("Islands: " + count(grid));
    }
}
