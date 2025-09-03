package bridge;

public class Mp4 extends FormatoVideo {
    public Mp4(PlataformaVideo plataforma, String nombreArchivo) {
        super(plataforma, nombreArchivo);
    }

    @Override
    public void reproducir() {
        System.out.println("\n🎬 REPRODUCIENDO VIDEO MP4");
        System.out.println("Archivo: " + nombreArchivo);
    }
}
