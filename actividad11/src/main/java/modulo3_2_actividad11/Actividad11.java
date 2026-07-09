package modulo3_2_actividad11;

public class Actividad11 {
    public static void main(String[] args) throws Exception {
        int caramelos = 29;
        int alumnos = 6;

        // TODO: calcula reparto y sobrantes.
        
        //reparto de caramelos
        int reparto = 29 / 6;
        int sobrantes = 29 % 6;
        
        
        System.out.println("Cada alumno recibe: " + reparto);
        System.out.println("Sobran: " + sobrantes);
    }
}
