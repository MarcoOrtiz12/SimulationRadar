public class Target {

    private String id;
    private double x;
    private double y;
    private double velocityX;
    private double velocityY;

    public Target( String id , double x , double y , double velocityX , double velocityY) {
        this.id = id;
        this.x = x;
        this.y = y;
        this.velocityX = velocityX;
        this.velocityY = velocityY;
    }

    public void update(double deltaTime) {
        x += velocityX * deltaTime;
        y += velocityY * deltaTime;
    }
    public String getId() {
        return id;
    }
    public double getX() {
        return x;
    }
    public double getY() {
        return y;
    }

    @Override 
    public String toString() {
        return id + 
                " - X: " + x + 
                " - Y: " + y; 
    }

}