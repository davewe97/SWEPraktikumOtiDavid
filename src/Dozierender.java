public class Dozierender {

private String name;
private String fakultaet;
private int bueronummer;

public Dozierender (String name, String fakultaet, int bueronummer){
    this.name = name;
    this.fakultaet = fakultaet;
    this.bueronummer = bueronummer;
}

public String getName() {
    return this.name;
}

public void SetName(String name){
    this.name = name;
}

public String getFakultaet(){
    return this.fakultaet;
}

public void SetFakultaet(String fakultaet) {
    this.fakultaet = fakultaet;
}

public int getBueronummer(){
    return this.bueronummer;
}

public void setBueronummer(int bueronummer){
    this.bueronummer = bueronummer;
}

public void frageBeantworten (Studierender name, String antwort) {
System.out.println(this.getName() + " antwortet " + name.getName() + ": " + antwort);
}

public String feedbackErhalten (Studierender name, String feedback){
System.out.println("Feedback von " + name.getName() + " an " + this.name + ": " + feedback);
return feedback;
}

}

