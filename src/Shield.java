public class Shield {
    private double defense;
    private int level = 1;

    static private double baseDefense = 20;

    public Shield() {
        this.defense = getdefenseshield();
    }

    public void uplevelShield() {
        level++;
        this.defense = getdefenseshield();
    }

    public void showStetusShield() {
        IO.println("shield Level : " + this.level);
        IO.println("shield Defense : " + this.defense);
    }

    public double getdefenseshield() {
        return baseDefense * ( 1 + 0.05 * level);
    }

    public double getSpeedShield(double baseSpeed) {
        return baseSpeed * (0.1 + 0.08 * level);
    }
}
