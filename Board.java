public class Board {
    public static final int SIZE = 15;
    private final Tile[][] plateau = new Tile[SIZE][SIZE];

    public boolean isWithinBounds(int row, int col) {
        return row >= 0 && row < SIZE && col >= 0 && col < SIZE;
    }

    public boolean isCellEmpty(int row, int col) {
        checkBounds(row, col);
        return plateau[row][col] == null;
    }

    public Tile getTile(int row, int col) {
        checkBounds(row, col);
        return plateau[row][col];
    }

    public boolean placeTile(int row, int col, Tile tile) {
        checkBounds(row, col);
        if (tile == null || plateau[row][col] != null) {
            return false;
        }
        plateau[row][col] = tile;
        return true;
    }

    private void checkBounds(int row, int col) {
        if (!isWithinBounds(row, col)) {
            throw new IndexOutOfBoundsException(
                    "Position (" + row + ", " + col + ") is outside the 15x15 board."
            );
        }
    }

    public void printBoard() {
        for (int r = 0; r < SIZE; r++) {
            for (int c = 0; c < SIZE; c++) {
                if (plateau[r][c] == null) {
                    System.out.print(". ");
                } else {
                    String id = plateau[r][c].getId();
                    System.out.print((id.equals(" ") ? "_" : id) + " ");
                }
            }
            System.out.println();
        }
    }
}