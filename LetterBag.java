import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public final class LetterBag {
    private static final String LETTERS = "ABCDEFGHIJKLMNOPQRSTUVWXYZ "; // ' ' = blank/joker
    private static final int[] POINTS = {
            1, 3, 3, 2, 1, 4, 2, 4, 1, 8, 5, 1, 3, 1, 1, 3, 10, 1, 1, 1, 1, 4, 4, 8, 4, 10, 0
    };
    private static final int[] AMOUNT = {
            9, 2, 2, 4, 12, 2, 3, 2, 9, 1, 1, 4, 2, 6, 8, 2, 1, 6, 4, 6, 4, 2, 2, 1, 2, 1, 2
    };

    private final List<Tile> tiles = new ArrayList<>();

    public LetterBag() {
        refillAndShuffle();
    }

    public void refillAndShuffle() {
        tiles.clear();
        for (int i = 0; i < LETTERS.length(); i++) {
            String letter = String.valueOf(LETTERS.charAt(i));
            int pointValue = POINTS[i];
            int copies = AMOUNT[i];

            for (int c = 0; c < copies; c++) {
                tiles.add(new Tile(letter, pointValue, 1));
            }
        }
        Collections.shuffle(tiles);
    }

    public Tile drawTile() {
        if (tiles.isEmpty()) {
            return null;
        }
        return tiles.remove(tiles.size() - 1);
    }

    public List<Tile> drawTiles(int count) {
        List<Tile> drawn = new ArrayList<>();
        for (int i = 0; i < count && !tiles.isEmpty(); i++) {
            drawn.add(drawTile());
        }
        return drawn;
    }

    public int remainingCount() {
        return tiles.size();
    }

    public boolean isEmpty() {
        return tiles.isEmpty();
    }
}
