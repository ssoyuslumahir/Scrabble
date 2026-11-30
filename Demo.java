import java.util.List;

public class Demo {
    public static void main(String[] args) {
        LetterBag bag = new LetterBag();
        Board board = new Board();

        System.out.println("Total tiles in bag at start: " + bag.remainingCount());
        List<Tile> rack = bag.drawTiles(7);
        System.out.println("Drew " + rack.size() + " tiles; remaining in bag: " + bag.remainingCount());

        // Place first few drawn tiles across the center row (row 7)
        int col = 7;
        for (Tile t : rack) {
            if (col < Board.SIZE && board.placeTile(7, col, t)) {
                col++;
            }
        }

        System.out.println("\n15x15 Board after placing drawn tiles:");
        board.printBoard();
    }
}