// un nodo del arbol, puede ser una pregunta o una hoja con la respuesta final
public class Nodo {

    // si es pregunta
    String pregunta;
    String dato;      // que dato del inversionista se revisa
    double limite;    // numero con el que se compara
    Nodo si;
    Nodo no;

    // si es hoja
    boolean hoja;
    String inversion;
    String explicacion;
    String riesgo;
    double tasa;      // rendimiento anual aproximado en %

    // constructor para un nodo de pregunta
    public Nodo(String pregunta, String dato, double limite) {
        this.pregunta = pregunta;
        this.dato = dato;
        this.limite = limite;
        this.hoja = false;
    }

    // constructor para una hoja
    public Nodo(String inversion, String explicacion, String riesgo, double tasa) {
        this.inversion = inversion;
        this.explicacion = explicacion;
        this.riesgo = riesgo;
        this.tasa = tasa;
        this.hoja = true;
    }

    // revisa si el inversionista cumple la condicion del nodo
    public boolean cumple(Inversionista inv) {
        switch (dato) {
            case "fondo":
                return inv.fondoEmergencia;
            case "plazo":
                return inv.plazo >= limite;
            case "monto":
                return inv.monto >= limite;
            case "edad":
                return inv.edad < limite;
            case "riesgo bajo":
                return inv.riesgo.equals("baja");
            case "riesgo alto":
                return inv.riesgo.equals("alta");
            default:
                return false;
        }
    }

    // texto corto para mostrar el nodo en el arbol
    public String texto() {
        if (hoja) {
            return "[" + inversion + "]  riesgo " + riesgo + ", " + tasa + "% anual";
        }
        return pregunta;
    }
}