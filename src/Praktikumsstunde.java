public class Praktikumsstunde {
    
    private String thema; 
    private String datum;
    private String uhrzeit;
    private String raum;
    private String aufgaben;

    public Praktikumsstunde (String thema, String datum, String uhrzeit, String raum, String aufgaben){
        this.thema = thema;
        this.datum = datum;
        this.uhrzeit = uhrzeit;
        this.raum = raum;
        this.aufgaben = aufgaben;
    }

    public String getThema(){
        return this.thema;
    }
    public void setThema(String thema){
        this.thema = thema;
    }
    public String getDatum(){
        return this.datum;
    }    
    public void setDatum(String datum){
        this.datum = datum;
    }
    public String getUhrzeit(){
        return this.uhrzeit;
    }
    public void setUhrzeit(String uhrzeit){
        this.uhrzeit = uhrzeit;
    }

    public String getRaum(){
        return this.raum;
    }
    public void setRaum(String raum){
        this.raum = raum;
    }
    public String getAufgaben(){
        return this.aufgaben;
    }
    public void setAufgaben(String aufgaben){
        this.aufgaben = aufgaben;
    }
    

    public void zeigeInformationen(){
        System.out.println("Informationen zur Praktikumsstunde:");
        System.out.println("Thema: " + this.thema);
        System.out.println("Datum: " + this.datum);
        System.out.println("Uhrzeit: " + this.uhrzeit);
        System.out.println("Raum: " + this.raum);
        System.out.println("Aufgaben: " + this.aufgaben);
    }

}
