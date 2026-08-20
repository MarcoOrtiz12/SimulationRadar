public class Detection {

    private String targetId;
    private double distance;
    private double angle;

    public Detection(String targetId, double distance, double angle) {
        this.targetId = targetId;
        this.distance = distance;
        this.angle = angle;
    }

    public String getTargetId() {
        return targetId;
    }

    public double getDistance() {
        return distance;
    }

    public double getAngle() {
        return angle;
    }

    @Override
    public String toString() {
        return String.format(
                "%s | Distance: %.2f m | Angle: %.2f°",
                targetId,
                distance,
                angle
        );
    }
}