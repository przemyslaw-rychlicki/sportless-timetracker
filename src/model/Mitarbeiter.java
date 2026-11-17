package model;

/**
 * Repräsentiert einen Mitarbeiter der Sportless GmbH.
 */
public class Mitarbeiter {
    private int mitarbeiterId;
    private String vorname;
    private String nachname;
    private String abteilung;

    public Mitarbeiter(String vorname, String nachname, String abteilung) {
        this.vorname = vorname;
        this.nachname = nachname;
        this.abteilung = abteilung;
    }

    public Mitarbeiter(int mitarbeiterId, String vorname, String nachname, String abteilung) {
        this(vorname, nachname, abteilung);
        this.mitarbeiterId = mitarbeiterId;
    }

    public int getMitarbeiterId() {
        return mitarbeiterId;
    }

    public void setMitarbeiterId(int mitarbeiterId) {
        this.mitarbeiterId = mitarbeiterId;
    }

    public String getVorname() {
        return vorname;
    }

    public void setVorname(String vorname) {
        this.vorname = vorname;
    }

    public String getNachname() {
        return nachname;
    }

    public void setNachname(String nachname) {
        this.nachname = nachname;
    }

    public String getAbteilung() {
        return abteilung;
    }

    public void setAbteilung(String abteilung) {
        this.abteilung = abteilung;
    }

    @Override
    public String toString() {
        return vorname + " " + nachname + " [" + abteilung + "]";
    }
}
