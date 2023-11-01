package board;

public class Position {
    public int x_value;
    public int y_value;

    public Position(int x, int y){
        x_value = x;
        y_value = y;
    }

    public void setPosition(int x, int y){
        x_value = x;
        y_value = y;
    }

    public int getX_value() {
        return x_value;
    }
    
    public int getY_value() {
        return y_value;
    }
}
