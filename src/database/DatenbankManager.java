package database;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

/**
 * Verwaltet die Verbindung und Initialisierung der SQLite-Datenbank.
 */
public class DatenbankManager {

    private static final String DB_URL = "jdbc:sqlite:sportless_timetracker.db";

    /**
     * Stellt eine Verbindung zur Datenbank her und aktiviert Fremdschlüssel-Unterstützung.
     */
    public static Connection verbunden() throws SQLException {
        try {
            Class.forName("org.sqlite.JDBC");
        } catch (ClassNotFoundException e) {
            System.err.println("[FEHLER] SQLite-Treiber nicht gefunden: " + e.getMessage());
        }

        Connection verbindung = DriverManager.getConnection(DB_URL);
        try (Statement stmt = verbindung.createStatement()) {
            stmt.execute("PRAGMA foreign_keys = ON;");
        }
        return verbindung;
    }

    /**
     * Erstellt die Tabellen für Mitarbeiter und Arbeitszeiten, falls sie nicht existieren.
     */
    public static void datenbankInitialisieren() {
        String erstelleMitarbeiterTabelle =
                "CREATE TABLE IF NOT EXISTS mitarbeiter (" +
                        "  mitarbeiter_id INTEGER PRIMARY KEY AUTOINCREMENT," +
                        "  vorname TEXT NOT NULL," +
                        "  nachname TEXT NOT NULL," +
                        "  abteilung TEXT" +
                        ");";

        String erstelleArbeitszeitTabelle =
                "CREATE TABLE IF NOT EXISTS arbeitszeit (" +
                        "  arbeitszeit_id INTEGER PRIMARY KEY AUTOINCREMENT," +
                        "  mitarbeiter_id INTEGER," +
                        "  datum TEXT NOT NULL," +
                        "  arbeitsstunden REAL DEFAULT 0.0," +
                        "  ueberstunden REAL DEFAULT 0.0," +
                        "  fehlstunden REAL DEFAULT 0.0," +
                        "  taetigkeit TEXT," +
                        "  FOREIGN KEY (mitarbeiter_id) REFERENCES mitarbeiter(mitarbeiter_id) ON DELETE CASCADE" +
                        ");";

        try (Connection verbindung = verbunden();
             Statement stmt = verbindung.createStatement()) {

            stmt.execute(erstelleMitarbeiterTabelle);
            stmt.execute(erstelleArbeitszeitTabelle);
            System.out.println("[INFO] Datenbank erfolgreich initialisiert.");

        } catch (SQLException e) {
            System.err.println("[FEHLER] Fehler bei der Datenbankinitialisierung: " + e.getMessage());
        }
    }
}

