import java.text.spi.DateFormatProvider;

public class Main {public static void main(String[] args) { 

    Studierender studierenderDavid = new Studierender("Studierender David", 12345, "UXD");
    Dozierender dozentWittmann = new Dozierender("Dozent Wittmann", "Informatik", 789);
    Vorlesungsstunde vorlesungsstunde1 = new Vorlesungsstunde("Einführung in Softwareentwicklung", "01.10.2024", "10:00");
    Praktikumsstunde praktikumsstunde1 = new Praktikumsstunde("Erste Schritte in der Softwareentwicklung", "02.10.2024", "14:00", "Raum 101", "Installation der Entwicklungsumgebung, erstes Hello World Projekt");
    
    System.out.println();
    studierenderDavid.frageStellen(dozentWittmann, "Wann können wir heute gehen?");
    dozentWittmann.frageBeantworten(studierenderDavid, "Wenn ihr fertig seid.");
    System.out.println();
    studierenderDavid.sprechstundenanfrage(dozentWittmann);
    dozentWittmann.feedbackErhalten(studierenderDavid, "Super erster Praktikumsblock!");
    System.out.println();

    Lehrveranstaltung lehrveranstaltungSWE2 = new Lehrveranstaltung("SWE2", dozentWittmann, 30, 15, 15);
    lehrveranstaltungSWE2.fügeVorlesungsstundeHinzu(vorlesungsstunde1);
    lehrveranstaltungSWE2.fügePraktikumsstundeHinzu(praktikumsstunde1);
    lehrveranstaltungSWE2.fügeTeilnehmerHinzu(studierenderDavid);
    lehrveranstaltungSWE2.zeigeVeranstaltungsdetails();

}
}

