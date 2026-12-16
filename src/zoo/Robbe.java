package zoo;

public class Robbe extends Tier {
    private final String spielzeug;

    public Robbe(String name, int alter, String spielzeug) {
        super(name, alter);
        this.spielzeug = spielzeug;
    }

    public void balancieren() {
        System.out.println(getName() + " balanciert: " + spielzeug);
    }

    @Override
    public void trainieren() {
        balancieren();
        super.trainieren();
    }

    @Override
    public void infoAusgeben() {
        System.out.print("Robbe (" + spielzeug + ") | ");
        super.infoAusgeben();
    }
}
