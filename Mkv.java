package bridge;

public class Mkv extends FormatoVideo{
    public Mkv(PlataformaVideo plataforma, String nombreArchivo) {
        super(plataforma, nombreArchivo);
    }

    @Override
    public void reproducir() {
        System.out.println("\n🎬 REPRODUCIENDO VIDEO MKV");
        System.out.println("Archivo: " + nombreArchivo);
    }
}
