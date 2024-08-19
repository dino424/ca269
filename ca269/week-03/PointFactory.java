class Point implements GridQuadrant, CompareQuadrant {
    private double x, y;
    public Point (double x, double y){
        this.x = x;
        this.y = y;
    }
    public boolean isInSameQuadrant(Point other){
        return this.getQuadrant() == other.getQuadrant();
    }
    public Quadrant getQuadrant(){
        x = this.getX();
        y = this.getY();


        if (x < 0){
            if (y < 0){
                return  Quadrant.Q3;
            } else{
                return Quadrant.Q2;
            }
        }
        if (x == 0){
            return null;
        }

        if (x > 0){
            if (y > 0){
                return Quadrant.Q1;
            } else {
                return Quadrant.Q4;
            }
        }
        return null;

    }

    public double getX() {
        return this.x;
    }
    public double getY() {
        return this.y;
    }

}

enum Quadrant {
    Q1, // x +ve, y +ve
    Q2, // x -ve, y +ve
    Q3, // x -ve, y -ve
    Q4; // x +ve, y -ve
}

interface GridQuadrant {
    Quadrant getQuadrant();
        // if point is at (0,0) return null
}



interface CompareQuadrant {
    boolean isInSameQuadrant(Point other);
}

interface PointMaker {
    Point makePoint(double x, double y); // returns point with given x,y
    int countPointsCreated(); // returns count of points created via factory
}
// TODO: create class PointFactory which implements the interface PointMaker

public class PointFactory implements PointMaker{
    public static int counter = 0;
    private static final int MAX_POINTS = 100;
    public int countPointsCreated(){
        return counter;
    }
    public Point makePoint(double x, double y){
        if (counter < MAX_POINTS) {
            counter += 1;
            return new Point(x,y);
        }
        return null;
    }

}
