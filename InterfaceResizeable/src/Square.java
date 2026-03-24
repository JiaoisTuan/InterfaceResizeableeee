

public class Square extends  Rectangle {

    public Square(double side) {
        super(side, side);
    }

    public double getSide() {
        return getWidth(); // lấy từ Rectangle
    }

    public void setSide(double side) {
        setWidth(side);
        setLength(side);
    }

    @Override
    public void resize(double percent) {
        double newSide = getSide() * (1 + percent / 100);
        setSide(newSide);
    }
}