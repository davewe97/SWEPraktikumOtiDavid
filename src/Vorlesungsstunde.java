public class Vorlesungsstunde {
 
    private String thema; 
    private String datum;
    private String uhrzeit;

    public Vorlesungsstunde (String thema, String datum, String uhrzeit){
        this.thema = thema;
        this.datum = datum;
        this.uhrzeit = uhrzeit;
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

    public void zeigeInformationen(){
        System.out.println("Informationen zur Vorlesungsstunde:");
        System.out.println("Thema: " + this.thema);
        System.out.println("Datum: " + this.datum);
        System.out.println("Uhrzeit: " + this.uhrzeit);
    }

}