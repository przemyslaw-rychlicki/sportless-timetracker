package main;

import database.DatenbankManager;
import model.Arbeitszeit;
import model.Mitarbeiter;
import repository.ArbeitszeitRepository;
import repository.MitarbeiterRepository;

import java.time.LocalDate;
import java.util.List;
import java.util.Locale;
import java.util.Scanner;

/**
 * Einstiegspunkt der Konsolenanwendung Sportless GmbH TimeTracker.
 */
public class Main {

    public static void main(String[] args) {

        DatenbankManager.datenbankInitialisieren();

        MitarbeiterRepository mitarbeiterRepo = new MitarbeiterRepository();
        ArbeitszeitRepository arbeitszeitRepo = new ArbeitszeitRepository();

        Scanner scanner = new Scanner(System.in);
        scanner.useLocale(Locale.US);

        System.out.println("=================================================");
        System.out.println("   WILLKOMMEN BEI SPORTLESS GMBH TIMETRACKER    ");
        System.out.println("=================================================");

        boolean running = true;

        while (running) {
            System.out.println("\n--- HAUPTMENÜ ---");
            System.out.println("1. Mitarbeiter hinzufügen");
            System.out.println("2. Alle Mitarbeiter anzeigen");
            System.out.println("3. Mitarbeiter löschen");
            System.out.println("4. Arbeitszeit loggen");
            System.out.println("5. Chronik / Berichte anzeigen");
            System.out.println("6. Zeiteintrag bearbeiten");
            System.out.println("7. Zeiteintrag löschen");
            System.out.println("8. Programm beenden");
            System.out.print("Wählen Sie eine Option (1-8): ");

            if (!scanner.hasNextInt()) {
                System.out.println("[FEHLER] Bitte eine Zahl von 1 bis 8 eingeben!");
                scanner.nextLine();
                continue;
            }

            int auswahl = scanner.nextInt();
            scanner.nextLine();

            switch (auswahl) {
                case 1:
                    System.out.print("Vorname (Eingabe '0' zum Abbrechen): ");
                    String vorname = scanner.nextLine();

                    if (vorname.equals("0")) {
                        System.out.println("[INFO] Vorgang abgebrochen. Zurück zum Hauptmenü.");
                        continue;
                    }

                    System.out.print("Nachname: ");
                    String nachname = scanner.nextLine();
                    System.out.print("Abteilung (z.B. IT, Management): ");
                    String abteilung = scanner.nextLine();

                    mitarbeiterRepo.speichern(new Mitarbeiter(vorname, nachname, abteilung));
                    break;

                case 2:
                    System.out.println("\n--- MITARBEITER LISTE ---");
                    List<Mitarbeiter> maListe = mitarbeiterRepo.holeAlle();
                    if (maListe.isEmpty()) {
                        System.out.println("Keine Mitarbeiter in der Datenbank.");
                    } else {
                        for (Mitarbeiter m : maListe) {
                            System.out.println("ID: " + m.getMitarbeiterId() + " | " + m);
                        }
                    }
                    break;

                case 3:
                    try {
                        System.out.print("Geben Sie die zu löschende Mitarbeiter-ID ein (Eingabe '0' zum Abbrechen): ");
                        int delMaId = scanner.nextInt();
                        scanner.nextLine();

                        if (delMaId == 0) {
                            System.out.println("[INFO] Vorgang abgebrochen. Zurück zum Hauptmenü.");
                            continue;
                        }
                        mitarbeiterRepo.loeschen(delMaId);
                    } catch (Exception e) {
                        System.out.println("[FEHLER] Ungültige Eingabe!");
                        scanner.nextLine();
                    }
                    break;

                case 4:
                    try {
                        System.out.print("Mitarbeiter-ID (Eingabe '0' zum Abbrechen): ");
                        int mId = scanner.nextInt();

                        if (mId == 0) {
                            System.out.println("[INFO] Vorgang abgebrochen. Zurück zum Hauptmenü.");
                            scanner.nextLine();
                            continue;
                        }

                        System.out.print("Arbeitsstunden (z.B. 8.0): ");
                        double stunden = scanner.nextDouble();
                        System.out.print("Überstunden (z.B. 1.5): ");
                        double ueber = scanner.nextDouble();
                        System.out.print("Fehlstunden (z.B. 0.0): ");
                        double fehl = scanner.nextDouble();
                        scanner.nextLine();
                        System.out.print("Tätigkeit: ");
                        String taetigkeit = scanner.nextLine();

                        Arbeitszeit neuerEintrag = new Arbeitszeit(mId, LocalDate.now(), stunden, ueber, fehl, taetigkeit);
                        arbeitszeitRepo.eintragen(neuerEintrag);
                    } catch (Exception e) {
                        System.out.println("[FEHLER] Ungültige Eingabe bei den Zahlenwerten! Bitte Punkt als Trennzeichen nutzen.");
                        scanner.nextLine();
                    }
                    break;

                case 5:
                    System.out.println("\n--- CHRONIK FILTERN ---");
                    System.out.println("Geben Sie den Zeitraum ein (z.B. '2026' für Jahr, '2026-10' für Monat, '0' für Abbrechen):");
                    System.out.print("Filtersuchbegriff: ");
                    String filter = scanner.nextLine();

                    if (filter.equals("0")) {
                        System.out.println("[INFO] Vorgang abgebrochen. Zurück zum Hauptmenü.");
                        continue;
                    }

                    List<Arbeitszeit> azListe = arbeitszeitRepo.holeGefiltert(filter);
                    System.out.println("\n--- GEFILTERTE EINTRÄGE ---");
                    if (azListe.isEmpty()) {
                        System.out.println("Keine Einträge für diesen Zeitraum gefunden.");
                    } else {
                        for (Arbeitszeit az : azListe) {
                            System.out.println("Eintrag-ID: " + az.getArbeitszeitId() +
                                    " | Mitarbeiter-ID: " + az.getMitarbeiterId() +
                                    " | Datum: " + az.getDatum() +
                                    " | Std: " + az.getArbeitsstunden() +
                                    " | Überstd: " + az.getUeberstunden() +
                                    " | Fehlstd: " + az.getFehlstunden() +
                                    " | Job: " + az.getTaetigkeit());
                        }
                    }
                    break;

                case 6:
                    try {
                        System.out.print("Geben Sie die zu bearbeitende Eintrag-ID ein (Eingabe '0' zum Abbrechen): ");
                        int editId = scanner.nextInt();
                        if (editId == 0) {
                            System.out.println("[INFO] Vorgang abgebrochen.");
                            scanner.nextLine();
                            continue;
                        }

                        System.out.print("Neue Arbeitsstunden: ");
                        double nStunden = scanner.nextDouble();
                        System.out.print("Neue Überstunden: ");
                        double nUeber = scanner.nextDouble();
                        System.out.print("Neue Fehlstunden: ");
                        double nFehl = scanner.nextDouble();
                        scanner.nextLine();
                        System.out.print("Neue Tätigkeit: ");
                        String nTaetigkeit = scanner.nextLine();

                        Arbeitszeit updateEintrag = new Arbeitszeit(editId, 0, LocalDate.now(), nStunden, nUeber, nFehl, nTaetigkeit);
                        arbeitszeitRepo.aktualisieren(updateEintrag);
                    } catch (Exception e) {
                        System.out.println("[FEHLER] Ungültige Eingabe! Änderungen nicht gespeichert.");
                        scanner.nextLine();
                    }
                    break;

                case 7:
                    try {
                        System.out.print("Geben Sie die zu löschende Eintrag-ID ein (Eingabe '0' zum Abbrechen): ");
                        int deleteId = scanner.nextInt();
                        scanner.nextLine();

                        if (deleteId == 0) {
                            System.out.println("[INFO] Vorgang abgebrochen.");
                            continue;
                        }
                        arbeitszeitRepo.loeschen(deleteId);
                    } catch (Exception e) {
                        System.out.println("[FEHLER] Ungültige Eingabe!");
                        scanner.nextLine();
                    }
                    break;

                case 8:
                    System.out.println("Anwendung wird geschlossen. Auf Wiedersehen!");
                    running = false;
                    break;

                default:
                    System.out.println("Ungültige Option. Bitte erneut versuchen.");
            }
        }

        scanner.close();
    }
}

