package modulo3_2_actividad15;

public class Actividad15 {
    public static void main(String[] args) throws Exception {
        int monedas = 12;
        int enemigosDerrotados = 3;
        int tiempoRestante = 45;

        // TODO: monedas valen 10, enemigos 100 y cada segundo restante 2.
        
        //calculo de puntos por categorias
        int totalMonedas = monedas*10;
        int totalEnemigos = enemigosDerrotados * 100;
        int tiempoTotal = tiempoRestante * 2;
        
        //sumo los puntos obtenidos
        int puntuacionFinal = totalMonedas + totalEnemigos + tiempoTotal;
        
        System.out.println("Puntuacion total: " + puntuacionFinal);
    }
}
