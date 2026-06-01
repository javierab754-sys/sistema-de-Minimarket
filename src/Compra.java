import java.util.ArrayList;

public class Compra {
    private String nombreCliente;
    private ArrayList<Producto> productos;

    public Compra (String nombreCliente) {
        this.nombreCliente = nombreCliente;
        this.productos = new ArrayList<>();

    }

    public Compra(String nombreCliente, ArrayList<Producto> producto) {
        this.nombreCliente = nombreCliente;
        this.productos = producto;
    }

    public String getNombreCliente() {
        return nombreCliente;
    }

    public void setNombreCliente(String nombreCliente) {
        this.nombreCliente = nombreCliente;
    }
    public void agregarproducto(Producto producto){
        productos.add(producto);
    }

    public void mostrarcompra (){
        System.out.println("Nombre Cliente: " + nombreCliente);
        System.out.println("compra: ");
        for (int i = 0; i< productos.size(); i++ ) {
            productos.get(i).mostrarInfo();
        }
    }
    public double calcularCompra(){
        double total = 0;
        for (int i = 0; i< productos.size(); i++) {
            total = total + productos.get(i).getPrecio();
        }
        return total;
    }
}
