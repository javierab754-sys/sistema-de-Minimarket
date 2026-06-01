public class Main {
public static void main(String[] args) {
    Producto p1 = new Producto("papas", 10000, 10);
Producto p2 = new Producto("galletasoreo", 5990, 5);
Producto p3 = new Producto( "confort", 8990, 20);

Compra compra1 =new Compra("Javiera");
Compra compra2 =new Compra ("Javiera");
Compra compra3 =new Compra ("Javiera");

compra1.agregarproducto(p1);
compra1.agregarproducto(p2);

compra1.mostrarcompra();
    System.out.println("total a pagar: " + compra1.calcularCompra());

}

}