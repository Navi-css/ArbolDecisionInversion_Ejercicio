// datos de la persona que quiere invertir
public class Inversionista {

    String nombre;
    int edad;
    double monto;           // dinero que quiere invertir
    int plazo;              // en anios
    String riesgo;          // baja, media o alta
    boolean fondoEmergencia;

    public Inversionista(String nombre, int edad, double monto, int plazo, String riesgo, boolean fondoEmergencia) {
        this.nombre = nombre;
        this.edad = edad;
        this.monto = monto;
        this.plazo = plazo;
        this.riesgo = riesgo;
        this.fondoEmergencia = fondoEmergencia;
    }
}
