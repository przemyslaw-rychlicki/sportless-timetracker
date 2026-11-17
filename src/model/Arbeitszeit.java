package model;

import java.time.LocalDate;

/**
 * Repräsentiert einen erfassten Arbeitszeiteintrag eines Mitarbeiters.
 */
public class Arbeitszeit {
    private int arbeitszeitId;
    private int mitarbeiterId;
    private LocalDate datum;
    private double arbeitsstunden;
    private double ueberstunden;
    private double fehlstunden;
    private String taetigkeit;

    public Arbeitszeit(int mitarbeiterId, LocalDate datum, double arbeitsstunden,
                       double ueberstunden, double fehlstunden, String taetigkeit) {
        this.mitarbeiterId = mitarbeiterId;
        this.datum = datum;
        this.arbeitsstunden = arbeitsstunden;
        this.ueberstunden = ueberstunden;
        this.fehlstunden = fehlstunden;
        this.taetigkeit = taetigkeit;
    }

    public Arbeitszeit(int arbeitszeitId, int mitarbeiterId, LocalDate datum, double arbeitsstunden,
                       double ueberstunden, double fehlstunden, String taetigkeit) {
        this(mitarbeiterId, datum, arbeitsstunden, ueberstunden, fehlstunden, taetigkeit);
        this.arbeitszeitId = arbeitszeitId;
    }

    public int getArbeitszeitId() {
        return arbeitszeitId;
    }

    public void setArbeitszeitId(int arbeitszeitId) {
        this.arbeitszeitId = arbeitszeitId;
    }

    public int getMitarbeiterId() {
        return mitarbeiterId;
    }

    public void setMitarbeiterId(int mitarbeiterId) {
        this.mitarbeiterId = mitarbeiterId;
    }

    public LocalDate getDatum() {
        return datum;
    }

    public void setDatum(LocalDate datum) {
        this.datum = datum;
    }

    public double getArbeitsstunden() {
        return arbeitsstunden;
    }

    public void setArbeitsstunden(double arbeitsstunden) {
        this.arbeitsstunden = arbeitsstunden;
    }

    public double getUeberstunden() {
        return ueberstunden;
    }

    public void setUeberstunden(double ueberstunden) {
        this.ueberstunden = ueberstunden;
    }

    public double getFehlstunden() {
        return fehlstunden;
    }

    public void setFehlstunden(double fehlstunden) {
        this.fehlstunden = fehlstunden;
    }

    public String getTaetigkeit() {
        return taetigkeit;
    }

    public void setTaetigkeit(String taetigkeit) {
        this.taetigkeit = taetigkeit;
    }
}
