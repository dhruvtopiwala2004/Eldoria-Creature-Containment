public class Main {
    public static void main(String[] args) {

        Dragon dragon = new Dragon("Flame", 9);
        Spirit spirit = new Spirit("Shadow", 6);
        Golem golem = new Golem("Rocky", 8);

        System.out.println("Name: " + dragon.getName());
        System.out.println("Threat Level: " + dragon.getThreatLevel());
        dragon.react();

        System.out.println();

        System.out.println("Name: " + spirit.getName());
        System.out.println("Threat Level: " + spirit.getThreatLevel());
        spirit.react();

        System.out.println();

        System.out.println("Name: " + golem.getName());
        System.out.println("Threat Level: " + golem.getThreatLevel());
        golem.react();
    }
}