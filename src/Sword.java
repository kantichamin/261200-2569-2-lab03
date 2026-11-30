public class Sword {
    private double Damage;
    private int level = 1;

    static private double baseDamage = 10;

    public Sword() {
        this.Damage = getDamageSword();
    }

    public void uplevelSword() {
        level++;
        this.Damage = getDamageSword();
    }

    public void showStetusSword() {
        IO.println("Sword Level : " + this.level);
        IO.println("Sword Damage : " + this.Damage);
    }

    public double getDamageSword() {
        return baseDamage * (1 + 0.1 * level);
    }

    public double getSpeedSword(double baseSpeed) {
        return baseSpeed * (0.1 + 0.04 * level);
    }
}
