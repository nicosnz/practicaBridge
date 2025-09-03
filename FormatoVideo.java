package bridge;

public abstract class FormatoVideo {
    protected PlataformaVideo plataforma;
    protected String nombreArchivo;
    public FormatoVideo(PlataformaVideo plataforma, String nombreArchivo) {
        this.plataforma = plataforma;
        this.nombreArchivo = nombreArchivo;
        plataforma.inicializarPlayer();
    }
    public abstract void reproducir();
}
