package sorts;

public class Player {

    private String name;
    public int point;

    public Player(String name, int point) {
        this.name = name;
        this.point = point;
    }

    @Override
    public String toString() {
        return name + " - " + point ;
    }

    public String getName() {
        return name;
    }

    public int getPoint() {
        return point;
    }
}
