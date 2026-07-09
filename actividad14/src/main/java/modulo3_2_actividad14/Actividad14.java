package modulo3_2_actividad14;

public class Actividad14 {
    public static void main(String[] args) throws Exception {
        double precio = 20.0;
        int cantidad = 3;
        double porcentajeDescuento = 10.0;
        
        double subtotal = precio * cantidad;
        double descuento = subtotal / 100.0 * 10.0;
        double total = subtotal - descuento;
        
        System.out.println("Subtotal: " +subtotal);
        System.out.println("Descuento: " +descuento);
        System.out.println("Total final: " +total);
        // TODO: calcula subtotal, descuento y total final.
    }
}
