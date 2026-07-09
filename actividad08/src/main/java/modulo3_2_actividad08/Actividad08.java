package modulo3_2_actividad08;

public class Actividad08 {
    public static void main(String[] args) throws Exception {
        int minutos = 135;
        double horasminutos = minutos / 60.0;
        int horas = minutos / 60;
        int minrestantes = minutos % 60;
        System.out.println("Horas: " +horas);
        System.out.println("Minutos restantes: " +minrestantes);
        
        // TODO: calcula horas completas y minutos restantes.
    }
}
