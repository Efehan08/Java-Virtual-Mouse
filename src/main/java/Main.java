import org.bytedeco.opencv.opencv_core.Mat;
import org.bytedeco.opencv.global.opencv_highgui; // Görüntü penceresi için

public class Main {
    public static void main(String[] args) {
        KameraYoneticisi kamera = new KameraYoneticisi();
        ElGozlemcisi gozlemci = new ElGozlemcisi();
        FareMotoru fare = new FareMotoru();

        System.out.println("Sistem başlatıldı. Yeşil nesneyi kameraya gösterin...");

        while (true) {
            // 1. Kameradan ham görüntüyü al
            Mat hamGörüntü = kamera.getKare();

            if (hamGörüntü.empty()) continue;

            // 2. Gözlemciye gönder ve parmak (mavi nesne) konumunu al
            ParmakNoktalari noktalar = gozlemci.analizEt(hamGörüntü);

            // 3. Eğer mavi nesne bulunduysa fareyi oynat
            if (noktalar.isaretX > 0 && noktalar.isaretY > 0) {
                fare.fareyiOynat(noktalar.isaretX, noktalar.isaretY);
            }

            // 4. (Opsiyonel ama Önemli) Kameranın ne gördüğünü göster
            // Bu satır sayesinde "Ben şu an neyi takip ediyorum?" sorusunu cevaplarsın
            opencv_highgui.imshow("Sanal Fare Takip", hamGörüntü);

            // Pencerenin kapanmaması ve sistemin nefes alması için kısa bir bekleme
            if (opencv_highgui.waitKey(1) == 27) break; // ESC tuşuna basınca kapanır

            try {
                Thread.sleep(10); // İşlemciyi yormayalım
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }

        kamera.kapat();
        System.exit(0);
    }
}