package modulo3_2_actividad14;

public class Actividad14 {
    public static void main(String[] args) throws Exception {
        double precio = 20.0;
        int cantidad = 3;
        double porcentajeDescuento = 10.0;
        double subtotal;
        double descuento;
        // TODO: calcula subtotal, descuento y total final.
        System.out.println("Subtotal: "+ (subtotal =(precio * cantidad)));
        System.out.println("Descuento: " + (descuento = subtotal / 10.0));
        System.out.println("Total final: " + (subtotal - descuento) );
    }
}
