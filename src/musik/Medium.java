package musik;

public class Medium {
    private final String name;
    private final int laenge;
    private int abspielAnzahl;

    public Medium(String name, int laenge) {
        this.name = name;
        this.laenge = laenge;
        this.abspielAnzahl = 0;
    }

    public String getName() {
        return name;
    }

    public int getLaenge() {
        return laenge;
    }

    public int getAbspielAnzahl() {
        return abspielAnzahl;
    }

    public void abspielen() {
        abspielAnzahl++;
        System.out.println(name + " wird abgespielt.");
    }

    public void infoAusgeben() {
        System.out.println(name + " | " + laenge + " s | Aufrufe: " + abspielAnzahl);
    }
}
