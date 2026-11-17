package repository;

import database.DatenbankManager;
import model.Arbeitszeit;

import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

/**
 * Repository für alle Datenbankoperationen bezüglich der Arbeitszeiten.
 */
public class ArbeitszeitRepository {

    /**
     * Protokolliert einen neuen Arbeitszeiteintrag in der Datenbank.
     */
    public void eintragen(Arbeitszeit eintrag) {
        String sql = "INSERT INTO arbeitszeit (mitarbeiter_id, datum, arbeitsstunden, ueberstunden, fehlstunden, taetigkeit) " +
                "VALUES (?, ?, ?, ?, ?, ?)";

        try (Connection verbindung = DatenbankManager.verbunden();
             PreparedStatement stmt = verbindung.prepareStatement(sql)) {

            stmt.setInt(1, eintrag.getMitarbeiterId());
            stmt.setString(2, eintrag.getDatum().toString());
            stmt.setDouble(3, eintrag.getArbeitsstunden());
            stmt.setDouble(4, eintrag.getUeberstunden());
            stmt.setDouble(5, eintrag.getFehlstunden());
            stmt.setString(6, eintrag.getTaetigkeit());

            stmt.executeUpdate();
            System.out.println("[INFO] Arbeitszeit erfolgreich registriert.");

        } catch (SQLException e) {
            System.err.println("[FEHLER] Konnte Arbeitszeit nicht speichern: " + e.getMessage());
        }
    }

    /**
     * Holt Einträge aus der Datenbank, gefiltert nach Datums-Muster (z.B. "2026" oder "2026-10").
     */
    public List<Arbeitszeit> holeGefiltert(String datumsMuster) {
        List<Arbeitszeit> liste = new ArrayList<>();
        String sql = "SELECT * FROM arbeitszeit WHERE datum LIKE ? ORDER BY datum DESC";

        try (Connection verbindung = DatenbankManager.verbunden();
             PreparedStatement stmt = verbindung.prepareStatement(sql)) {

            stmt.setString(1, datumsMuster + "%");

            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    Arbeitszeit eintrag = new Arbeitszeit(
                            rs.getInt("arbeitszeit_id"),
                            rs.getInt("mitarbeiter_id"),
                            LocalDate.parse(rs.getString("datum")),
                            rs.getDouble("arbeitsstunden"),
                            rs.getDouble("ueberstunden"),
                            rs.getDouble("fehlstunden"),
                            rs.getString("taetigkeit")
                    );
                    liste.add(eintrag);
                }
            }
        } catch (SQLException e) {
            System.err.println("[FEHLER] Fehler beim Laden der Chronik: " + e.getMessage());
        }
        return liste;
    }

    /**
     * Aktualisiert einen bestehenden Arbeitszeiteintrag in der Datenbank.
     */
    public void aktualisieren(Arbeitszeit eintrag) {
        String sql = "UPDATE arbeitszeit SET arbeitsstunden = ?, ueberstunden = ?, fehlstunden = ?, taetigkeit = ? " +
                "WHERE arbeitszeit_id = ?";

        try (Connection verbindung = DatenbankManager.verbunden();
             PreparedStatement stmt = verbindung.prepareStatement(sql)) {

            stmt.setDouble(1, eintrag.getArbeitsstunden());
            stmt.setDouble(2, eintrag.getUeberstunden());
            stmt.setDouble(3, eintrag.getFehlstunden());
            stmt.setString(4, eintrag.getTaetigkeit());
            stmt.setInt(5, eintrag.getArbeitszeitId());

            int betroffeneZeilen = stmt.executeUpdate();
            if (betroffeneZeilen > 0) {
                System.out.println("[INFO] Eintrag erfolgreich aktualisiert.");
            } else {
                System.out.println("[WARN] Kein Eintrag mit dieser ID gefunden.");
            }

        } catch (SQLException e) {
            System.err.println("[FEHLER] Fehler beim Aktualisieren des Eintrags: " + e.getMessage());
        }
    }

    /**
     * Löscht einen Zeiteintrag aus der Datenbank anhand der ID.
     */
    public void loeschen(int arbeitszeitId) {
        String sql = "DELETE FROM arbeitszeit WHERE arbeitszeit_id = ?";

        try (Connection verbindung = DatenbankManager.verbunden();
             PreparedStatement stmt = verbindung.prepareStatement(sql)) {

            stmt.setInt(1, arbeitszeitId);
            int betroffeneZeilen = stmt.executeUpdate();

            if (betroffeneZeilen > 0) {
                System.out.println("[INFO] Eintrag erfolgreich gelöscht.");
            } else {
                System.out.println("[WARN] Kein Eintrag mit dieser ID gefunden.");
            }

        } catch (SQLException e) {
            System.err.println("[FEHLER] Fehler beim Löschen des Eintrags: " + e.getMessage());
        }
    }
}
