public class Lehrveranstaltung {
    
private String titel;
private Dozierender dozent;
private Studierender[] teilnehmerliste;
private Vorlesungsstunde[] vorlesungsstunde;
private Praktikumsstunde[] praktikumsstunde;


public Lehrveranstaltung (String titel, Dozierender dozent, int maxTeilnehmer, int maxVorlesungsstunden, int maxPraktikumsstunden){
    this.titel = titel;
    this.dozent = dozent;
    this.teilnehmerliste = new Studierender[maxTeilnehmer];
    this.vorlesungsstunde = new Vorlesungsstunde[maxVorlesungsstunden];
    this.praktikumsstunde = new Praktikumsstunde[maxPraktikumsstunden];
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
public Vorlesungsstunde[] getVorlesungsstunde(){
    return vorlesungsstunde;
}
public void setVorlesungsstunde(Vorlesungsstunde[] vorlesungsstunde){
    this.vorlesungsstunde = vorlesungsstunde;
}
public Praktikumsstunde[] getPraktikumsstunde(){
    return praktikumsstunde;
}
public void setPraktikumsstunde(Praktikumsstunde[] praktikumsstunde){
    this.praktikumsstunde = praktikumsstunde;
}  


public void fügeTeilnehmerHinzu(Studierender teilnehmer){
    for (int i = 0; i<teilnehmerliste.length; i++){
        if (teilnehmerliste[i] == null){
            teilnehmerliste[i] = teilnehmer;
            System.out.println("Teilnehmer " + teilnehmer.getName() + " erfolgreich hinzugefügt.");
            System.out.println();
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


public void fügeVorlesungsstundeHinzu(Vorlesungsstunde vorlesungsstunde){
    for (int i = 0; i<this.vorlesungsstunde.length; i++){
        if (this.vorlesungsstunde[i] == null){
            this.vorlesungsstunde[i] = vorlesungsstunde;
            return;
        }
    } System.out.println("Konnte nicht hinzugefügt werden. Vorlesungsplan ist voll!");
}

public void fügePraktikumsstundeHinzu(Praktikumsstunde praktikumsstunde){
    for (int i = 0; i<this.praktikumsstunde.length; i++){
        if (this.praktikumsstunde[i] == null){
            this.praktikumsstunde[i] = praktikumsstunde;
            return;
        }
    } System.out.println("Konnte nicht hinzugefügt werden. Praktikumsplan ist voll!");
}

public void zeigeVeranstaltungsdetails(){
    System.out.println("Dozent: " + dozent.getName());
    System.out.println();
    
    System.out.println("Vorlesungsplan: ");
    System.out.println();
    for (int i = 0; i<vorlesungsstunde.length; i++){
        if (vorlesungsstunde[i] != null){
            System.out.println((i + 1) + ": ");
            vorlesungsstunde[i].zeigeInformationen();
            System.out.println();
        }
    }
    System.out.println();

    System.out.println("Praktikumsplan: ");
    System.out.println();
    for (int i = 0; i<praktikumsstunde.length; i++){
        if (praktikumsstunde[i] != null){
            System.out.println((i + 1) + ": ");
            praktikumsstunde[i].zeigeInformationen();
            System.out.println();
        }
    }
    System.out.println();


    System.out.println("Teilnehmerliste: ");
    for (int i = 0; i<teilnehmerliste.length; i++){
        if (teilnehmerliste[i] != null){
            System.out.println((i + 1) + ": " + teilnehmerliste[i].getName());
        }   
    }
    System.out.println();


}
}