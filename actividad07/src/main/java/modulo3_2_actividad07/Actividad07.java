package modulo3_2_actividad07;

public class Actividad07 {
    public static void main(String[] args) throws Exception {
        double precioUnitario = 15.0;
        int cantidad = 2;
        double iva = 0.21;
        
        double subtotal = precioUnitario * cantidad;
        System.out.println("Subtotal: "+ subtotal);
        
        double impuesto = subtotal * iva;
        System.out.println("Impuestos: "+impuesto);
        
        double total = subtotal + impuesto;
        System.out.println("Total: "+total);


        // TODO: calcula subtotal, impuesto y total.
    }
}
