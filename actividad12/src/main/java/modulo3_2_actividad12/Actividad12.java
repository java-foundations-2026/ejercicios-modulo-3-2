package modulo3_2_actividad12;

public class Actividad12 {
    public static void main(String[] args) throws Exception {
        int horasTrabajadas = 35;
        double pagoPorHora = 12.5;
        double bono = 50.0;
        double semanal = horasTrabajadas * pagoPorHora;
        double total = bono + semanal;

        // TODO: calcula el sueldo semanal total.
        System.out.println("Sueldo semanal: " + semanal);
        System.out.println("Bono: " + bono);
        System.out.println("Total: " + total);
    }
}
