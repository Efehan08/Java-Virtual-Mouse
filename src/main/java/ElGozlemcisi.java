import org.bytedeco.opencv.opencv_core.*;
import org.bytedeco.opencv.global.opencv_imgproc;
import org.bytedeco.opencv.global.opencv_core;
import java.awt.Toolkit;
import java.awt.Dimension;

public class ElGozlemcisi {
    private int ekranGenisligi;
    private int ekranYuksekligi;

    // Scalar yerine doğrudan Mat olarak tanımlıyoruz ki metodun istediği tipe uysun
    private Mat yesilAltLimit;
    private Mat yesilUstLimit;

    public ElGozlemcisi() {
        Dimension screenSize = Toolkit.getDefaultToolkit().getScreenSize();
        this.ekranGenisligi = (int) screenSize.getWidth();
        this.ekranYuksekligi = (int) screenSize.getHeight();

        // Scalar değerlerini birer Mat içine hapsediyoruz (1x1 boyutunda birer piksel gibi)
        yesilAltLimit = new Mat(new Scalar(30, 100, 50, 0));
        yesilUstLimit = new Mat(new Scalar(85, 255, 255, 0));
    }

    public ParmakNoktalari analizEt(Mat kare) {
        ParmakNoktalari noktalar = new ParmakNoktalari();

        // 1. Görüntüyü çevir
        Mat islenmisKare = new Mat();
        opencv_core.flip(kare, islenmisKare, 1);

        // 2. Renk uzayını değiştir (BGR -> HSV)
        Mat hsvKare = new Mat();
        opencv_imgproc.cvtColor(islenmisKare, hsvKare, opencv_imgproc.COLOR_BGR2HSV);

        // 3. Mavi rengi filtrele (Hata veren yer burasıydı, artık düzeldi)
        Mat maske = new Mat();
        opencv_core.inRange(hsvKare, yesilAltLimit, yesilUstLimit, maske);

        // 4. Mavi kütleyi hesapla
        Moments momentler = opencv_imgproc.moments(maske);
        double alan = momentler.m00();

        if (alan > 500) {
            int merkezX = (int) (momentler.m10() / alan);
            int merkezY = (int) (momentler.m01() / alan);

            // Koordinatları ekrana oranla
            noktalar.isaretX = (merkezX * ekranGenisligi) / 640;
            noktalar.isaretY = (merkezY * ekranYuksekligi) / 480;
        }

        return noktalar;
    }
}