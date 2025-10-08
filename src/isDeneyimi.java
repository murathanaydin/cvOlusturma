public class isDeneyimi {
    private String sirketAdi;
    private String pozisyon;
    private String tarihAraligi;
    private String aciklama;

    public isDeneyimi(String sirketAdi,String pozisyon,String tarihAraligi,String aciklama) {
        this.sirketAdi=sirketAdi;
        this.pozisyon=pozisyon;
        this.tarihAraligi=tarihAraligi;
        this.aciklama=aciklama;
    }

    public String getSirketAdi(){return sirketAdi;}
    public String getPozisyon(){return pozisyon;}
    public String getTarihAraligi(){return tarihAraligi;}
    public String getAciklama(){return aciklama;}

}
