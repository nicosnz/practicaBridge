package bridge;

public class Linux implements PlataformaVideo {
    private boolean inicializado = false;

    @Override
    public void inicializarPlayer() {
        System.out.println("🔷 LINUX: Inicializando DirectShow API...");
        inicializado = true;
    }

    @Override
    public void pausarReproduccion() {
        System.out.println("   ⏸️ LINUX: Pausando via DirectShow");
    }

    @Override
    public void pararReproduccion() {
        System.out.println("   ⏹️ LINUX: Deteniendo y limpiando recursos DirectX");
    }

    @Override
    public void ajustarVolumen(int volumen) {
        System.out.println("   🔊 LINUX: Volumen ajustado a " + volumen + "% via LINUX Audio");
    }
}
