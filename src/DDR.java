public class DDR extends MemoriaRam {

    private TipoDDR tipo;

    public DDR(String nombre, String fabricante, double precio, int consumo, TipoDDR tipo) {
        super(nombre, fabricante, precio, consumo);
        this.tipo = tipo;
    }

    public TipoDDR getTipo() {
        return tipo;
    }
}