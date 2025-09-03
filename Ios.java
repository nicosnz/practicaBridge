package bridge;

public class Ios implements PlataformaVideo{
    private boolean inicializado = false;
    @Override
    public void inicializarPlayer() {
        System.out.println("🔷 Ios: Inicializando DirectShow API...");
        inicializado = true;
    }

    @Override
    public void pausarReproduccion() {
        System.out.println("   ⏸️ Ios Pausando via DirectShow");
    }

    @Override
    public void pararReproduccion() {
        System.out.println("   ⏹️ Ios: Deteniendo y limpiando recursos DirectX");
    }

    @Override
    public void ajustarVolumen(int volumen) {
        System.out.println("   🔊 Ios: Volumen ajustado a " + volumen + "% via Ios Audio");
    }
}
