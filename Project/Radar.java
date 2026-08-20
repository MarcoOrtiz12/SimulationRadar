import java.util.Random;

public class Radar {

    private double x;
    private double y;

    private double maxDistance;
    private double distanceNoise;
    private double angleNoise;

    private Random random;

    public Radar(
            double x,
            double y,
            double maxDistance,
            double distanceNoise,
            double angleNoise
    ) {

        this.x = x;
        this.y = y;

        this.maxDistance = maxDistance;
        this.distanceNoise = distanceNoise;
        this.angleNoise = angleNoise;

        this.random = new Random();
    }

    public Detection detect(Target target) {

        double dx = target.getX() - x;
        double dy = target.getY() - y;

        double distance = Math.sqrt(
                dx * dx + dy * dy
        );

        // El radar no puede detectar objetivos fuera de su alcance
        if (distance > maxDistance) {
            return null;
        }

        double angle = Math.toDegrees(
                Math.atan2(dy, dx)
        );

        // Ruido de medición
        distance += generateNoise(distanceNoise);
        angle += generateNoise(angleNoise);

        return new Detection(
                target.getId(),
                distance,
                angle
        );
    }

    private double generateNoise(double magnitude) {

        return (random.nextDouble() * 2 - 1) * magnitude;
    }
}