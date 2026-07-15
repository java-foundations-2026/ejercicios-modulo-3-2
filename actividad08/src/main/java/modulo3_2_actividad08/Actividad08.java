package modulo3_2_actividad08;

public class Actividad08 {
    public static void main(String[] args) throws Exception {
        int minutos = 135;
        int horas = minutos / 60 ;
        int rest = minutos - (horas * 60);

        // TODO: calcula horas completas y minutos restantes.
        
        System.out.println("Horas: " + horas);
        System.out.println("Minutos restantes: " + rest);
    }
}
