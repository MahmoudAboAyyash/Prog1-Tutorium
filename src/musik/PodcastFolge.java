package musik;

public class PodcastFolge extends Medium {
    private final int folgenNummer;
    private final String kurzbeschreibung;

    public PodcastFolge(String name, int laenge, int folgenNummer, String kurzbeschreibung) {
        super(name, laenge);
        this.folgenNummer = folgenNummer;
        this.kurzbeschreibung = kurzbeschreibung;
    }

    public int getFolgenNummer() {
        return folgenNummer;
    }

    public String getKurzbeschreibung() {
        return kurzbeschreibung;
    }

    @Override
    public void infoAusgeben() {
        System.out.print("Folge " + folgenNummer + " | " + kurzbeschreibung + " | ");
        super.infoAusgeben();
    }
}
