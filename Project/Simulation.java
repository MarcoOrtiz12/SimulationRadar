import java.util.ArrayList;

public class Simulation {
    private ArrayList<Target> targets;

    public Simulation() {
        targets = new ArrayList<>();
    }
    public void addTarget(Target target) {
        targets.add(target);
    }
    public void update(double deltaTime) {
        for (Target target : targets) {
            target.update(deltaTime);
        }
    }
    public void printTargets() {
        for(Target target : targets) {
            System.out.println(target);
        }
    }
    public void scan(Radar radar) {

    System.out.println("\n=== RADAR SCAN ===");

    for (Target target : targets) {

        Detection detection = radar.detect(target);

        if (detection != null) {
            System.out.println(detection);
            }
        }
    }
}
