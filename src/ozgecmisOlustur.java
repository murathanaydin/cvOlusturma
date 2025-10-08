import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.PDPage;
import org.apache.pdfbox.pdmodel.PDPageContentStream;
import org.apache.pdfbox.pdmodel.font.PDType0Font;
import org.apache.pdfbox.pdmodel.graphics.image.PDImageXObject;

import java.io.File;
import java.io.IOException;
import java.util.List;

public class ozgecmisOlustur {

    public static void pdfOlustur(OzgecmisBilgileri bilgiler, List<isDeneyimi> deneyimler, String fotoYolu, String ciktiYolu) {
        try (PDDocument belge = new PDDocument()) {

            // Yeni sayfa ekleme.
            PDPage sayfa = new PDPage();
            belge.addPage(sayfa);

            // Sayfaya içerik akışı oluşturma.
            PDPageContentStream icerik = new PDPageContentStream(belge, sayfa);

            // Fotoğraf ekleme.
            PDImageXObject foto = PDImageXObject.createFromFile(fotoYolu, belge);
            icerik.drawImage(foto, 50, 650, 100, 100);

            // Font yükleme
            PDType0Font fontBaslik = PDType0Font.load(belge, new File("C:\\Windows\\Fonts\\arialbd.ttf")); // Kalın Arial
            PDType0Font fontNormal = PDType0Font.load(belge, new File("C:\\Windows\\Fonts\\arial.ttf")); // Normal Arial

            // Başlık: İsim
            icerik.beginText();
            icerik.setFont(fontBaslik, 18);
            icerik.newLineAtOffset(170, 720);
            icerik.showText(bilgiler.getAdSoyad()); //isimi aldığımız get metodu.
            icerik.endText();

            // Kişisel bilgiler
            icerik.beginText();
            icerik.setFont(fontNormal, 12);
            icerik.newLineAtOffset(170, 700);
            icerik.showText("E-posta: " + bilgiler.getEposta());
            icerik.newLineAtOffset(0, -15);
            icerik.showText("Telefon: " + bilgiler.getTelefon());
            icerik.newLineAtOffset(0, -15);
            icerik.showText("Adres: " + bilgiler.getAdres());
            icerik.endText();

            // Beceri bölümü
            icerik.beginText();
            icerik.setFont(fontBaslik, 14);
            icerik.newLineAtOffset(50, 600);
            icerik.showText("Beceriler:");
            icerik.endText();

            icerik.beginText();
            icerik.setFont(fontNormal, 12);
            icerik.newLineAtOffset(50, 580);
            icerik.showText(bilgiler.getBeceriler());
            icerik.endText();

            // İş Deneyimleri
            float yKonumu = 540;
            for (isDeneyimi deneyim : deneyimler) {
                icerik.beginText();
                icerik.setFont(fontBaslik, 12);
                icerik.newLineAtOffset(50, yKonumu);
                icerik.showText(deneyim.getPozisyon() + " - " + deneyim.getSirketAdi());
                icerik.endText();

                yKonumu -= 15;
                icerik.beginText();
                icerik.setFont(fontNormal, 11);
                icerik.newLineAtOffset(50, yKonumu);
                icerik.showText(deneyim.getTarihAraligi());
                icerik.endText();

                yKonumu -= 15;
                icerik.beginText();
                icerik.setFont(fontNormal, 11);
                icerik.newLineAtOffset(50, yKonumu);
                icerik.showText(deneyim.getAciklama());
                icerik.endText();

                yKonumu -= 25;
            }

            // İçerik akışını kapat
            icerik.close();

            // PDF kaydet
            belge.save(ciktiYolu);
            System.out.println("PDF başarıyla oluşturuldu: " + ciktiYolu);

        } catch (IOException e) {
            System.err.println("PDF oluşturulurken hata oluştu: " + e.getMessage());
        }
    }
}
