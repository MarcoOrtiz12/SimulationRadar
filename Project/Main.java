public class Main {

    public static void main(String[] args) {

        Simulation simulation = new Simulation();

        Target target1 = new Target(
                "TGT-001",
                100,
                50,
                10,
                5
        );

        Target target2 = new Target(
                "TGT-002",
                200,
                100,
                -5,
                8
        );

        Target target3 = new Target(
                "TGT-003",
                -50,
                150,
                3,
                -4
        );

        simulation.addTarget(target1);
        simulation.addTarget(target2);
        simulation.addTarget(target3);

        Radar radar = new Radar(
                0,
                0,
                500,
                2,
                1
        );

        for (int i = 0; i < 10; i++) {

            System.out.println(
                    "\n=== TIME: " + (i + 1) + "s ==="
            );

            simulation.update(1);

            simulation.scan(radar);
        }
    }
}