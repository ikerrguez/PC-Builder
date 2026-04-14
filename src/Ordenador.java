public class Ordenador {

    private Caja caja;
    private PlacaBase placa;
    private CPU cpu;
    private Refrigeracion refrigeracion;
    private FuenteAlimentacion fuente;

    public Ordenador(Caja caja, PlacaBase placa, CPU cpu,
                     Refrigeracion refrigeracion, FuenteAlimentacion fuente) {

        this.caja = caja;
        this.placa = placa;
        this.cpu = cpu;
        this.refrigeracion = refrigeracion;
        this.fuente = fuente;
    }

    public double calcularPrecio() {

        double total = 0;

        total += caja.getPrecio();
        total += placa.getPrecio();
        total += cpu.getPrecio();
        total += refrigeracion.getPrecio();
        total += fuente.getPrecio();

        return total;
    }

    public int calcularConsumo() {

        int total = 0;

        total += caja.getConsumo();
        total += placa.getConsumo();
        total += cpu.getConsumo();
        total += refrigeracion.getConsumo();

        return total;
    }


    public boolean encender() {

        return calcularConsumo() < fuente.getConsumo();
    }
}