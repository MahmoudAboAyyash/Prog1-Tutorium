package musik;

public class Lied extends Medium {
    private final String interpret;
    private boolean geliked;

    public Lied(String name, int laenge, String interpret) {
        super(name, laenge);
        this.interpret = interpret;
    }

    public String getInterpret() {
        return interpret;
    }

    public boolean isGeliked() {
        return geliked;
    }

    public void liken() {
        geliked = true;
    }

    @Override
    public void infoAusgeben() {
        System.out.print("Lied von " + interpret);
        if (geliked) {
            System.out.print(" [Like]");
        }
        System.out.print(" | ");
        // Medium ergänzt den Titel, die Länge und die Anzahl der Aufrufe.
        super.infoAusgeben();
    }
}
