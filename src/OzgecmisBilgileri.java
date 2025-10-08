public class OzgecmisBilgileri {

    private String adSoyad;
    private String eposta;
    private String telefon;
    private String adres;
    private String beceriler;

    public OzgecmisBilgileri(String adSoyad, String eposta, String telefon, String adres, String beceriler) {

        this.adSoyad = adSoyad;
        this.eposta = eposta;
        this.telefon = telefon;
        this.adres = adres;
        this.beceriler = beceriler;
    }

    public String getAdSoyad() { return adSoyad; }
    public String getEposta() { return eposta; }
    public String getTelefon() { return telefon; }
    public String getAdres() { return adres; }
    public String getBeceriler() { return beceriler; }

}
