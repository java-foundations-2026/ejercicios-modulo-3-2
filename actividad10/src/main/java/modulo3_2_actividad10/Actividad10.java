package modulo3_2_actividad10;

public class Actividad10 {
    public static void main(String[] args) throws Exception {
        double radio = 3.0;
        double pi = 3.1416;
        double perim = radio * (pi + pi);
        double area = pi * (radio * radio);

        // TODO: calcula perimetro y area.
        System.out.println("Perímetro: " + perim);
        System.out.println("Area: " + area);
    }
}
