public class RPGcharacters {
    private String name;
    private double hp;
    private int mana;
    private int level = 1;
    private double damage;
    private double defense;
    private double speed;
    private Sword sword;
    private Shield shield;

    static private double basedamage = 5;
    static private double basedefense = 0;
    static private double basespeed = 20;

    public RPGcharacters(String name) {
        this.name = name;
        this.hp = maxHP();
        this.mana = maxMana();
        this.speed = maxSpeed();
        this.damage = basedamage;
        this.defense = basedefense;
    }

    public double maxHP() {
        return 100 + 10 * level;
    }

    public int maxMana() {
        return 50 + 2 * level;
    }

    public double maxSpeed() {
        return basespeed * (0.1 + 0.03 * level);
    }

    public void updateStats() {
        this.damage = basedamage;
        this.defense = basedefense;
        this.speed = maxSpeed();

        if (this.sword != null) {
            this.damage = this.damage + this.sword.getDamageSword();
            this.speed = this.speed - this.sword.getSpeedSword(basespeed);
        }

        if (this.shield != null) {
            this.defense = this.defense + this.shield.getdefenseshield();
            this.speed = this.speed - this.shield.getSpeedShield(basespeed);
        }

        if (this.speed < 0) {
            this.speed = 0;
        }
    }

    public void equipSword(Sword sword) {
        this.sword = sword;
        updateStats();
    }

    public void equipShield(Shield shield) {
        this.shield = shield;
        updateStats();
    }

    public void removelSword() {
        if (this.sword != null) {
            this.sword = null;
            updateStats();
            IO.println("The sword has been removed.");
        }
    }

    public void removelShield() {
        if (this.shield != null) {
            this.shield = null;
            updateStats();
            IO.println("The shield has been removed.");
        }
    }

    public void upLevelSword(Sword sword) {
        if (sword != null) {
            sword.uplevelSword();
            if (this.sword == sword) {
                updateStats();
            }
        }
    }

    public void upLevelShield(Shield shield) {
        if (shield != null) {
            shield.uplevelShield();
            if (this.shield == shield) {
                updateStats();
            }
        }
    }

    public void levelUp() {
        this.level++;
        this.hp = maxHP();
        this.mana = maxMana();
        updateStats();
    }

    public void attack(RPGcharacters target) {
        if (this.mana >= 10) {
            IO.println(this.name + " attacks " + target.name);
            IO.println("Damage : " + this.damage);
            IO.println("use mana : 10");
            this.mana -= 10;
            target.takeDamage(this.damage);
        } else {
            IO.println("Insufficient mana cannot attack.");
        }
    }

    public void takeDamage(double Damage) {
        double Damagetaken = Damage - this.defense;
        if (Damagetaken < 0) {
            Damagetaken = 0;
        }
        this.hp = this.hp - Damagetaken;
        if (this.hp < 0) {
            this.hp = 0;
        }
        showStetus();
    }

    public void showStetus() {
        updateStats();
        IO.println("--- Status : " + this.name + " ---");
        IO.println("HP : " + this.hp);
        IO.println("Mana : " + this.mana);
        IO.println("Level : " + this.level);
        IO.println("Damage : " + this.damage);
        IO.println("Defense : " + this.defense);
        IO.println("Speed : " + this.speed);
        if(this.hp == 0) IO.println(this.name + " Die.");
    }

    public void showStetusitem() {
        IO.println("--- item : " + this.name + " ---");
        if (this.sword == null) IO.println(this.name + " has no sword.");
        else this.sword.showStetusSword();
        if (this.shield == null) IO.println(this.name + " has no shield.");
        else this.shield.showStetusShield();
    }
}
