# Sportless GmbH TimeTracker

Einfache Konsolenanwendung in Java zur Verwaltung von Mitarbeitern und deren Arbeitszeiten. Die Daten werden lokal in einer SQLite-Datenbank gespeichert.

## Was das Programm kann

* **Mitarbeiter verwalten:** Mitarbeiter anlegen, auflisten und löschen (inkl. `ON DELETE CASCADE` für verknüpfte Arbeitszeiten).
* **Zeiten erfassen:** Arbeits-, Über- und Fehlstunden sowie die Tätigkeit eintragen.
* **Berichte filtern:** Gespeicherte Einträge nach Jahr (`2026`) oder Monat (`2026-10`) durchsuchen.
* **Einträge anpassen:** Bestehende Zeiteinträge bearbeiten oder entfernen.

## Tech-Stack & Aufbau

* **Java 21** & **SQLite (JDBC)**
* **Aufbau:**
    * `main` – Konsolenmenü und Eingabevalidierung
    * `model` – Datenklassen (`Mitarbeiter`, `Arbeitszeit`)
    * `repository` – SQL-Abfragen mit `PreparedStatement`
    * `database` – DB-Verbindung und Tabellenerstellung beim Start

## Projekt starten

1. Repo klonen:
   ```bash
   git clone https://github.com/przemyslaw-rychlicki/sportless-timetracker.git
   ```
2. In **IntelliJ IDEA** öffnen und den **SQLite-JDBC-Treiber** einbinden (falls nicht automatisch geladen).
3. `src/main/Main.java` ausführen – die Datei `sportless_timetracker.db` wird beim ersten Start automatisch angelegt.

## Geplante Erweiterungen (TODO)

* [ ] Export der Monatsberichte als CSV-Datei
* [ ] Umstellung auf Maven/Gradle für automatisches Dependency-Management
