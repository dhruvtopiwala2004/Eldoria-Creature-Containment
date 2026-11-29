public class Creature {
    private String name;
    private int threatLevel;

    public Creature(String name, int threatLevel) {
        this.name = name;
        this.threatLevel = threatLevel;
    }

    public String getName() {
        return name;
    }

    public int getThreatLevel() {
        return threatLevel;
    }

    public void react() {
        System.out.println("Creature responds to containment.");
    }
}