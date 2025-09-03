package bridge;

public interface PlataformaVideo {
    void inicializarPlayer();
    void pausarReproduccion();
    void pararReproduccion();
    void ajustarVolumen(int volumen);

}
