package zoo;

public class Papagei extends Tier {
    private final String wort;

    public Papagei(String name, int alter, String wort) {
        super(name, alter);
        this.wort = wort;
    }

    public void sprechen() {
        System.out.println(getName() + " sagt: " + wort);
    }

    @Override
    public void trainieren() {
        sprechen();
        super.trainieren();
    }

    @Override
    public void infoAusgeben() {
        System.out.print("Papagei (" + wort + ") | ");
        super.infoAusgeben();
    }
}
