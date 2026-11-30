public class Main {
    public static void main(String[] args) {

        Creature[] roster = {
                new Dragon("Flame", 9),
                new Spirit("Shadow", 6),
                new Golem("Rocky", 8)
        };

        System.out.println("Royal Guard Creature Roster");
        System.out.println("---------------------------");

        for (Creature creature : roster) {
            System.out.println("Name: " + creature.getName());
            System.out.println("Threat Level: " + creature.getThreatLevel());

            creature.react();

            System.out.println();
        }
    }
}