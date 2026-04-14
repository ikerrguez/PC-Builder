public class FuenteAlimentacion extends Piezas{

    private int potencia;


    public FuenteAlimentacion(String nombre, String fabricante, double precio, int consumo,int potencia) {
        super(nombre, fabricante, precio, consumo);
        this.potencia = potencia;
    }

    public int getPotencia() {
        return potencia;
    }

}
