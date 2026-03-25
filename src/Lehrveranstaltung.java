public class Lehrveranstaltung {
    
private String titel;
private Dozierender dozent;
private Studierender[] teilnehmerliste;
private char[] vorlesungsplan;
private char vorlesungsstunde = 'v';
private char praktikumsstunde = 'p';

public Lehrveranstaltung (String titel, Dozierender dozent, int maxTeilnehmer, int maxVorlesungsstunden){
    this.titel = titel;
    this.dozent = dozent;
    this.teilnehmerliste = new Studierender[maxTeilnehmer];
    this.vorlesungsplan = new char[maxVorlesungsstunden];
}

public String getTitel(){
    return titel;
}

public void setTitel(String titel){
    this.titel = titel;
}

public Dozierender getDozent(){
    return dozent;
}

public void setDozent(Dozierender dozent){
    this.dozent = dozent;
}

public Studierender[] getTeilnehmerliste(){
    return teilnehmerliste;
}

public void setTeilnehmerliste(Studierender[] teilnehmerliste){
    this.teilnehmerliste = teilnehmerliste;
}

public void fügeTeilnehmerHinzu(Studierender teilnehmer){
    for (int i = 0; i<teilnehmerliste.length; i++){
        if (teilnehmerliste[i] == null){
            teilnehmerliste[i] = teilnehmer;
            System.out.println("Teilnehmer " + teilnehmer.getName() + " erfolgreich hinzugefügt.");
            return;
        }
    } System.out.println ("Teilnehmerliste ist voll!");
}


public void entferneTeilnehmer(Studierender teilnehmer){
    for (int i = 0; i<teilnehmerliste.length; i++){
        if (teilnehmerliste[i] == teilnehmer){
            teilnehmerliste[i] = null;
            System.out.println ("Teilnehmer " + teilnehmer.getName() + " erfolgreich entfernt.");
            return;
        }            
    } System.out.println ("Teilnehmerliste befindet sich nicht in der Liste.");
}


public void fügeVorlesungsstundeHinzu(char vorlesungsstunde){
    for (int i = 0; i<vorlesungsplan.length; i++){
        if (vorlesungsplan[i] == '\u0000'){
            vorlesungsplan[i] = vorlesungsstunde;
            System.out.println("An Stelle " + i + "befindet sich jetzt eine Vorlesungsstunde.");
            return;
        }
    } System.out.println("Konnte nicht hinzugefügt werden. Vorlesungsplan ist voll!");
}

public void fügePraktikumsstundeHinzu(char praktikumsstunde){
    for (int i = 0; i<vorlesungsplan.length; i++){
        if (vorlesungsplan[i] == '\u0000'){
            vorlesungsplan[i] = praktikumsstunde;
            System.out.println("An Stelle " + i + "befindet sich jetzt eine Praktikumsstunde.");
            return;
        }
    } System.out.println("Konnte nicht hinzugefügt werden. Vorlesungsplan ist voll!");
}

public void zeigeVeranstaltungsdetails(){
    System.out.println("Dozent: " + dozent.getName());
    System.out.println();
    
    System.out.println("Vorlesungsplan: ");
    for (int i = 0; i<vorlesungsplan.length; i++){
        System.out.println((i + 1) + ": " + vorlesungsplan[i]);
}
    System.out.println();


    System.out.println("Teilnehmerliste: ");
    for (int i = 0; i<teilnehmerliste.length; i++){
         System.out.println((i + 1) + ": " + teilnehmerliste[i].getName());
    }
    System.out.println();


}
}