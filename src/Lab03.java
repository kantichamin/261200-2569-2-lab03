public class Lab03 {
    void main() {
        RPGcharacters Courage = new RPGcharacters("Courage");
        RPGcharacters Eustace = new RPGcharacters("Eustace ");

        Sword sword = new Sword();
        Shield shield = new Shield();

        IO.println("--------- Show initial status ---------");
        Courage.showStetus();
        Courage.showStetusitem();
        Eustace.showStetusitem();

        Courage.equipSword(sword);
        Courage.upLevelSword(sword);
        Courage.upLevelSword(sword);
        Courage.upLevelShield(shield);
        Eustace.upLevelShield(shield);
        Eustace.equipShield(shield);

        Eustace.levelUp();
        Eustace.levelUp();

        IO.println("--------- Upgrade status and item---------");
        Courage.showStetus();
        Courage.showStetusitem();
        Eustace.showStetus();
        Eustace.showStetusitem();

        IO.println("--------- attack ---------");
        Courage.attack(Eustace);
        Courage.attack(Eustace);
        Courage.attack(Eustace);
        Courage.attack(Eustace);

        Courage.removelSword();
        Courage.showStetus();
    }
}
