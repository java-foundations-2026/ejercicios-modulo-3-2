package modulo3_2_actividad11;

public class Actividad11 {
    public static void main(String[] args) throws Exception {
        int caramelos = 29;
        int alumnos = 6;
        int reciben = caramelos / alumnos;
        int sobran = caramelos % alumnos;

        // TODO: calcula reparto y sobrantes.
        
        System.out.println("Cada alumno recibe: " + reciben);
        System.out.println("Sobran: " + sobran);
    }
}
