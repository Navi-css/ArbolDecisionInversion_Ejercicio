import java.util.ArrayList;

// arbol de decision que recomienda en que invertir
public class ArbolDecision {

    Nodo raiz;
    ArrayList<String> camino = new ArrayList<>();  // preguntas por las que paso la ultima evaluacion

    public ArbolDecision() {
        construirArbol();
    }

    // aqui se arma el arbol a mano, primero las hojas y luego las preguntas
    private void construirArbol() {
        // hojas (las respuestas finales)
        Nodo ahorros = new Nodo("cuenta de ahorros",
                "primero junta de 3 a 6 meses de gastos en una cuenta de ahorros, así no tienes que sacar tu inversión si pasa algo",
                "muy bajo", 2.5);
        Nodo ahorroProgramado = new Nodo("ahorro programado",
                "con poco dinero y poco tiempo conviene un ahorro programado en un banco o cooperativa, aportas un poco cada mes",
                "bajo", 4.0);
        Nodo poliza = new Nodo("póliza de acumulación (plazo fijo)",
                "dejas el dinero guardado en un banco o cooperativa por un tiempo fijo y te pagan una tasa segura",
                "bajo", 7.0);
        Nodo bonos = new Nodo("bonos del estado",
                "le prestas dinero al estado y te devuelve el dinero con intereses fijos, ideal si no te gustan los sustos",
                "bajo", 6.5);
        Nodo inmuebles = new Nodo("bienes raíces (departamento para alquilar)",
                "con un monto grande puedes comprar un departamento o terreno y ganar con el arriendo y con la plusvalía",
                "medio", 8.0);
        Nodo fondoIndexado = new Nodo("fondo indexado s&p 500",
                "compras un pedacito de las 500 empresas más grandes de ee.uu., diversificas sin tener que elegir acciones",
                "medio", 9.0);
        Nodo tecnologia = new Nodo("acciones de tecnología + 10% en bitcoin",
                "eres joven y puedes aguantar caídas fuertes, pones casi todo en acciones de tecnología y una parte pequeña en bitcoin",
                "alto", 12.0);
        Nodo dividendos = new Nodo("acciones que pagan dividendos",
                "acciones de empresas grandes que reparten parte de sus ganancias, crecen con el tiempo y te pagan cada cierto tiempo",
                "alto", 10.0);

        // preguntas, de abajo hacia arriba
        Nodo pEdad = new Nodo("¿tienes menos de 30 años?", "edad", 30);
        pEdad.si = tecnologia;
        pEdad.no = dividendos;

        Nodo pRiesgoAlto = new Nodo("¿tu tolerancia al riesgo es alta?", "riesgo alto", 0);
        pRiesgoAlto.si = pEdad;
        pRiesgoAlto.no = fondoIndexado;

        Nodo pMontoGrande = new Nodo("¿vas a invertir $20000 o más?", "monto", 20000);
        pMontoGrande.si = inmuebles;
        pMontoGrande.no = pRiesgoAlto;

        Nodo pRiesgoBajo = new Nodo("¿tu tolerancia al riesgo es baja?", "riesgo bajo", 0);
        pRiesgoBajo.si = bonos;
        pRiesgoBajo.no = pMontoGrande;

        Nodo pMontoMinimo = new Nodo("¿vas a invertir $1000 o más?", "monto", 1000);
        pMontoMinimo.si = poliza;
        pMontoMinimo.no = ahorroProgramado;

        Nodo pPlazo = new Nodo("¿puedes dejar el dinero 3 años o más?", "plazo", 3);
        pPlazo.si = pRiesgoBajo;
        pPlazo.no = pMontoMinimo;

        raiz = new Nodo("¿tienes un fondo de emergencia?", "fondo", 0);
        raiz.si = pPlazo;
        raiz.no = ahorros;
    }

    // baja por el arbol segun las respuestas del inversionista hasta llegar a una hoja
    public Nodo evaluar(Inversionista inv) {
        camino.clear();
        Nodo actual = raiz;
        while (!actual.hoja) {
            if (actual.cumple(inv)) {
                camino.add(actual.pregunta + "  -> sí");
                actual = actual.si;
            } else {
                camino.add(actual.pregunta + "  -> no");
                actual = actual.no;
            }
        }
        return actual;
    }

    // cuanto tendria al final con interes compuesto
    public double proyectar(double monto, double tasa, int plazo) {
        return monto * (1 + tasa / 100 * plazo);
    }

    // dibuja el arbol como texto (recursivo)
    public String mostrar() {
        StringBuilder sb = new StringBuilder();
        sb.append(raiz.texto()).append("\n");
        mostrar(raiz.si, "", "sí", true, sb);
        mostrar(raiz.no, "", "no", false, sb);
        return sb.toString();
    }

    private void mostrar(Nodo nodo, String espacio, String rama, boolean hayOtro, StringBuilder sb) {
        if (nodo == null) {
            return;
        }
        sb.append(espacio).append("+-- ").append(rama).append(": ").append(nodo.texto()).append("\n");
        String nuevoEspacio = espacio + (hayOtro ? "|   " : "    ");
        if (!nodo.hoja) {
            mostrar(nodo.si, nuevoEspacio, "sí", true, sb);
            mostrar(nodo.no, nuevoEspacio, "no", false, sb);
        }
    }

    // cuenta todos los nodos
    public int contarNodos(Nodo nodo) {
        if (nodo == null) {
            return 0;
        }
        return 1 + contarNodos(nodo.si) + contarNodos(nodo.no);
    }

    // cuenta solo las hojas (las inversiones posibles)
    public int contarHojas(Nodo nodo) {
        if (nodo == null) {
            return 0;
        }
        return contarHojas(nodo.si) + contarHojas(nodo.no);
    }

    // niveles que tiene el arbol
    public int altura(Nodo nodo) {
        if (nodo == null) {
            return 0;
        }
        return 1 + Math.max(altura(nodo.si), altura(nodo.no));
    }
}