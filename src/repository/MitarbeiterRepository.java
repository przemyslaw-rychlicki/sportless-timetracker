package repository;

import database.DatenbankManager;
import model.Mitarbeiter;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Repository für alle Datenbankoperationen bezüglich der Mitarbeiter.
 */
public class MitarbeiterRepository {

    /**
     * Speichert einen neuen Mitarbeiter in der Datenbank.
     */
    public void speichern(Mitarbeiter mitarbeiter) {
        String sql = "INSERT INTO mitarbeiter (vorname, nachname, abteilung) VALUES (?, ?, ?)";

        try (Connection verbindung = DatenbankManager.verbunden();
             PreparedStatement stmt = verbindung.prepareStatement(sql)) {

            stmt.setString(1, mitarbeiter.getVorname());
            stmt.setString(2, mitarbeiter.getNachname());
            stmt.setString(3, mitarbeiter.getAbteilung());

            stmt.executeUpdate();
            System.out.println("[INFO] Mitarbeiter erfolgreich hinzugefügt.");

        } catch (SQLException e) {
            System.err.println("[FEHLER] Konnte Mitarbeiter nicht speichern: " + e.getMessage());
        }
    }

    /**
     * Holt eine Liste aller Mitarbeiter aus der Datenbank.
     */
    public List<Mitarbeiter> holeAlle() {
        List<Mitarbeiter> liste = new ArrayList<>();
        String sql = "SELECT * FROM mitarbeiter ORDER BY nachname ASC";

        try (Connection verbindung = DatenbankManager.verbunden();
             Statement stmt = verbindung.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                Mitarbeiter mitarbeiter = new Mitarbeiter(
                        rs.getInt("mitarbeiter_id"),
                        rs.getString("vorname"),
                        rs.getString("nachname"),
                        rs.getString("abteilung")
                );
                liste.add(mitarbeiter);
            }
        } catch (SQLException e) {
            System.err.println("[FEHLER] Fehler beim Laden der Mitarbeiter: " + e.getMessage());
        }
        return liste;
    }

    /**
     * Löscht einen Mitarbeiter aus der Datenbank anhand der ID.
     */
    public void loeschen(int mitarbeiterId) {
        String sql = "DELETE FROM mitarbeiter WHERE mitarbeiter_id = ?";

        try (Connection verbindung = DatenbankManager.verbunden();
             PreparedStatement stmt = verbindung.prepareStatement(sql)) {

            stmt.setInt(1, mitarbeiterId);
            int betroffeneZeilen = stmt.executeUpdate();

            if (betroffeneZeilen > 0) {
                System.out.println("[INFO] Mitarbeiter erfolgreich gelöscht.");
            } else {
                System.out.println("[WARN] Kein Mitarbeiter mit dieser ID gefunden.");
            }

        } catch (SQLException e) {
            System.err.println("[FEHLER] Fehler beim Löschen des Mitarbeiters: " + e.getMessage());
        }
    }
}

