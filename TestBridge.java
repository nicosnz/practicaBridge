package bridge;

public class TestBridge {
    public static void main(String[] args) {
        PlataformaVideo windows = new Windows();
        PlataformaVideo ios = new Ios();
        PlataformaVideo linux = new Linux();
        Mp4 peliculaEnWindows = new Mp4(windows, "Avengers_Endgame.mp4");
        peliculaEnWindows.reproducir();
        Mp4 peliculaEnIos = new Mp4(ios, "Avengers_Endgame.mp4");
        peliculaEnIos.reproducir();
        Mp4 peliculaEnLinux = new Mp4(linux, "Avengers_Endgame.mp4");
        peliculaEnLinux.reproducir();
    }
}
