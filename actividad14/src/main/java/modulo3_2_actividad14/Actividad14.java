package modulo3_2_actividad14;

public class Actividad14 {
    public static void main(String[] args) throws Exception {
        double precio = 20.0;
        int cantidad = 3;
        double porcentajeDescuento = 10.0;
        
        double subt = precio * cantidad;
        double desc = subt * porcentajeDescuento / 100;
        double total = subt - desc;

        // TODO: calcula subtotal, descuento y total final.
        System.out.println("Subtotal: " + subt);
        System.out.println("Descuento: " + desc);
        System.out.println("Total final: " + total);
    }
}
