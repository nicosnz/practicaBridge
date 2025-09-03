package bridge;

public class Windows implements PlataformaVideo{
    private boolean inicializado = false;
    @Override
    public void inicializarPlayer() {
        System.out.println("🔷 WINDOWS: Inicializando DirectShow API...");
        inicializado = true;
    }

    @Override
    public void pausarReproduccion() {
        System.out.println("   ⏸️ WINDOWS Pausando via DirectShow");
    }

    @Override
    public void pararReproduccion() {
        System.out.println("   ⏹️ WINDOWS: Deteniendo y limpiando recursos DirectX");
    }

    @Override
    public void ajustarVolumen(int volumen) {
        System.out.println("   🔊 WINDOWS: Volumen ajustado a " + volumen + "% via WINDOWS Audio");
    }
}
