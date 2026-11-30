public class Tile {
    private String id;
    private int points;
    private int quantity;

    public Tile(String id, int points, int quantity) {
        this.id = id;
        this.points = points;
        this.quantity = quantity;
    }



    public String getId() {
        return id;
    }

    public int getPoints() {
        return points;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setId(String id) {
        this.id = id;
    }

    public void setPoints(int points) {
        this.points = points;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public void reduceByOne() {
        setQuantity(quantity - 1);
    }
}
