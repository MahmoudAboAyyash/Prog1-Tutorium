package zoo;

public class Tier {
    private final String name;
    private final int alter;
    private int punkte;

    public Tier(String name, int alter) {
        this.name = name;
        this.alter = alter;
        this.punkte = 0;
    }

    public String getName() {
        return name;
    }

    public int getAlter() {
        return alter;
    }

    public int getPunkte() {
        return punkte;
    }

    public void trainieren() {
        punkte++;
        System.out.println(name + " trainiert. Punkte: " + punkte);
    }

    public void infoAusgeben() {
        System.out.println(name + " | Alter: " + alter + " | Punkte: " + punkte);
    }
}
