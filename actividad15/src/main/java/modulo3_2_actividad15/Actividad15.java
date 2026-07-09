package modulo3_2_actividad15;

public class Actividad15 {
    public static void main(String[] args) throws Exception {
        int monedas = 12;
        int enemigosDerrotados = 3;
        int tiempoRestante = 45;
        
        int valorMonedas = 10;
        int valorEnemigos = 100;
        int valorSegundo = 2;
        
        // TODO: monedas valen 10, enemigos 100 y cada segundo restante 2.
        int puntuaciontotal = monedas * valorMonedas + enemigosDerrotados * valorEnemigos + tiempoRestante * valorSegundo;
        System.out.println("Puntuacion total: " +puntuaciontotal);
    }
}
