public class Piezas {
    private String nombre;
    private String fabricante;
    private double precio;
    private int consumo;

    public Piezas(String nombre, String fabricante, double precio, int consumo) {
        this.nombre = nombre;
        this.fabricante = fabricante;
        this.precio = precio;
        this.consumo = consumo;
    }

    public String getNombre() {
        return nombre;
    }

    public String getFabricante() {
        return fabricante;
    }

    public double getPrecio() {
        return precio;
    }

    public int getConsumo() {
        return consumo;
    }
}
