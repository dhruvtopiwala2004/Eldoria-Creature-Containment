public class Dragon extends Creature {

    public Dragon(String name, int threatLevel) {
        super(name, threatLevel);
    }

    @Override
    public void react() {
        System.out.println("Dragon breathes fire!");
    }

    @Override
    public void verifyContainment() {
        System.out.println("Dragon containment modified.");
    }
}