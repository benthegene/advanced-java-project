/**
 * Planet
 */
enum Planets {
    EARTH(9.81), MARS(3.71), MOON(1.62);
    private final double gravity;
    Planets(double g) { gravity = g; }
    double weight(double mass) {
        return mass * gravity;
    }
}
public class planet {
    public static void main(String[] args) {
        Planets p = Planets.MARS;
        System.out.println(p.weight(70));
        switch (p) {
            case MARS -> System.out.println("red planet");
            default -> System.out.println("other");
        }
    }
}
