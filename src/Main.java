import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        // Kişisel bilgiler
        OzgecmisBilgileri bilgiler = new OzgecmisBilgileri(
                "Ahmet Yılmaz",
                "ahmet.yilmaz@example.com",
                "0555 123 4567",
                "İstanbul, Türkiye",
                "Java, SQL, React, Problem Çözme"
        );

        // İş deneyimleri
        List<isDeneyimi> deneyimler = new ArrayList<>();
        deneyimler.add(new isDeneyimi("TechSoft", "Yazılım Geliştirici", "2022 - 2024", "Kurumsal uygulamalarda backend geliştirme."));
        deneyimler.add(new isDeneyimi("DataVision", "Stajyer Yazılımcı", "2021 - 2022", "Veritabanı ve API testleri gerçekleştirdim."));
        deneyimler.add(new isDeneyimi("CodeLabs", "Proje Asistanı", "2020 - 2021", "Proje belgelerini hazırladım ve yazılım ekibine destek verdim."));

        // PDF oluştur
        ozgecmisOlustur.pdfOlustur(bilgiler, deneyimler, "foto.jpg", "ozgecmis.pdf");
    }
}
