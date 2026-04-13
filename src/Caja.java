public class Caja extends Piezas {

    private TipoCaja tipo;

    public Caja(String nombre, String fabricante, double precio, int consumo, TipoCaja tipo) {
        super(nombre, fabricante, precio, consumo);
        this.tipo = tipo;
    }

    public TipoCaja getTipo() {
        return tipo;
    }
}