import java.util.ArrayList;

public class PlacaBase extends Piezas {

    private boolean gaming;
    private TipoCaja tipo;

    private ArrayList<MemoriaRam> memorias = new ArrayList<>();
    private ArrayList<GPU> gpus = new ArrayList<>();

    public PlacaBase(String nombre, String fabricante, double precio, int consumo, boolean gaming, TipoCaja tipo) {
        super(nombre, fabricante, precio, consumo);
        this.gaming = gaming;
        this.tipo = tipo;
    }
}