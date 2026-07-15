package modulo3_2_actividad07;

public class Actividad07 {
    public static void main(String[] args) throws Exception {
        double precioUnitario = 15.0;
        int cantidad = 2;
        
        double subt = precioUnitario * cantidad;
        double imp = (subt * 21) / 100;
        double total = imp + subt;

        // TODO: calcula subtotal, impuesto y total.
        System.out.println("Subtotal: " + subt);
        System.out.println("Impuesto: " + imp);
        System.out.println("Total: " + total);
    }
}
