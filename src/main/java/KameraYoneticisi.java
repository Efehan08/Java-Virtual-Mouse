import org.bytedeco.opencv.opencv_videoio.VideoCapture;
import org.bytedeco.opencv.opencv_core.Mat;

public class KameraYoneticisi {
    private VideoCapture kamera;
    private Mat kare;

    public KameraYoneticisi() {
        kamera = new VideoCapture(0);
        kare = new Mat();
        if (!kamera.isOpened()) {
            System.out.println("Kamera Açılamadı!");
        }
    }
    public Mat getKare() {
        kamera.read(kare); //Görüntüyü alır ve kare değişkenini doldurur
        return kare;
    }
    public void kapat() {
        kamera.release();
    }
}
