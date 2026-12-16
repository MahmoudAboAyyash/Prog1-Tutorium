package zoo;

public class Hund extends Tier {
    private final String trick;

    public Hund(String name, int alter, String trick) {
        super(name, alter);
        this.trick = trick;
    }

    public void vorfuehren() {
        System.out.println(getName() + " zeigt den Trick " + trick);
    }

    @Override
    public void trainieren() {
        vorfuehren();
        super.trainieren();
    }

    @Override
    public void infoAusgeben() {
        System.out.print("Hund (" + trick + ") | ");
        super.infoAusgeben();
    }
}
