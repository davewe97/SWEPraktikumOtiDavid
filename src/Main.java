import java.text.spi.DateFormatProvider;

public class Main {public static void main(String[] args) { 

    Studierender studierenderDavid = new Studierender("Studierender David", 12345, "UXD");
    Dozierender dozentWittmann = new Dozierender("Dozent Wittmann", "Informatik", 789);

    studierenderDavid.frageStellen(dozentWittmann, "Wann können wir heute gehen?");
    dozentWittmann.frageBeantworten(studierenderDavid, "Wenn ihr fertig seid.");

    studierenderDavid.sprechstundenanfrage(dozentWittmann);
    dozentWittmann.feedbackErhalten(studierenderDavid, "Super erster Praktikumsblock!");

    Lehrveranstaltung lehrveranstaltungSWE2 = new Lehrveranstaltung("Softwareentwicklung 2", dozentWittmann, 30, 15);
    lehrveranstaltungSWE2.fügeTeilnehmerHinzu(studierenderDavid);
    lehrveranstaltungSWE2.zeigeVeranstaltungsdetails();

}
}

