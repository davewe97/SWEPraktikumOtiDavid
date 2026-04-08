public class Studierender {
    
private String name;
private int matrikelnummer;
private String studiengang;

public Studierender (String name, int matrikelnummer, String studiengang){
    this.name = name;
    this.matrikelnummer = matrikelnummer;
    this.studiengang = studiengang;
}

public String getName() {
    return name;
}
public void setName(String name) {
    this.name = name;
}
public int getMatrikelnummer() {
    return matrikelnummer;
}
public void setMatrikelnummer(int matrikelnummer) {
    this.matrikelnummer = matrikelnummer;
}
public String getStudiengang() {
    return studiengang;
}
public void setStudiengang(String studiengang) {
    this.studiengang = studiengang;
}

public void frageStellen(Dozierender name, String frage){
System.out.println(this.getName() + " fragt " + name.getName() + ": " + frage);
}

public void sprechstundenanfrage(Dozierender name){
    System.out.println(this.name + " stellt eine Sprechstundenanfrage an " + name.getName() + ".");
}

}

