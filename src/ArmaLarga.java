/**
 * Paso 5 - Crear la clase ArmaLarga
 *          Hereda de Arma
 */
public class ArmaLarga extends Arma implements Comparable<ArmaLarga> {

    private static final int NIVEL_MIN = 1;
    private static final int NIVEL_MAX = 5;

    private boolean tieneSelloRenar;
    private String descripcionUso;   // justifica su uso
    private int nivel;               // de 1 a 5

    /**
     * @throws IllegalArgumentException si el nivel está fuera del rango 1 a 5.
     */
    public ArmaLarga(String marca, double calibre, int capacidadMuniciones, int alcanceMetros,
                     EstadoArma estado, boolean tieneSelloRenar, String descripcionUso, int nivel) {
        super(marca, calibre, capacidadMuniciones, alcanceMetros, estado);
        validarNivel(nivel);
        this.tieneSelloRenar = tieneSelloRenar;
        this.descripcionUso = descripcionUso;
        this.nivel = nivel;
    }

    private static void validarNivel(int nivel) {
        if (nivel < NIVEL_MIN || nivel > NIVEL_MAX) {
            throw new IllegalArgumentException("Nivel inválido: " + nivel
                    + ". Debe estar entre " + NIVEL_MIN + " y " + NIVEL_MAX + ".");
        }
    }

    /**
     * Un arma larga es mayor que otra si tiene mayor nivel.
     * Devuelve un número negativo, cero o positivo.
     */
    @Override
    public int compareTo(ArmaLarga otra) {
        return Integer.compare(this.nivel, otra.nivel);
    }

    public boolean isTieneSelloRenar() { return tieneSelloRenar; }
    public void setTieneSelloRenar(boolean tieneSelloRenar) { this.tieneSelloRenar = tieneSelloRenar; }

    public String getDescripcionUso() { return descripcionUso; }
    public void setDescripcionUso(String descripcionUso) { this.descripcionUso = descripcionUso; }

    public int getNivel() { return nivel; }
    public void setNivel(int nivel) {
        validarNivel(nivel);   // el setter también respeta la regla
        this.nivel = nivel;
    }

    @Override
    public String toString() {
        return "ArmaLarga{" + super.toString() + ", selloRenar=" + (tieneSelloRenar ? "sí" : "no")
                + ", uso='" + descripcionUso + "', nivel=" + nivel + "}";
    }
}
