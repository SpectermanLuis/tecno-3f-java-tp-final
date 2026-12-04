/**
 * Paso 2 - Crear la clase Policia
 * Representa a un policía.
 * Tiene una única arma asignada y pertenece a un escuadrón.
 */
public class Policia {

    private String nombre;
    private String apellido;
    private int legajo;
    private Escuadron escuadron;
    private Arma arma;

    /**
     * Constructor
     * El escuadrón y el arma se completan después con
     * agregarPolicia(...) y asignarArma(...).
     */
    public Policia(String nombre, String apellido, int legajo) {
        this.nombre = nombre;
        this.apellido = apellido;
        this.legajo = legajo;
    }

    /**
     * Asigna un arma al policía actualizando ambos lados de la relación.
     *
     * Política elegida: se RECHAZA la asignación (IllegalStateException) si
     * - el policía ya tiene un arma, o
     * - el arma ya está asignada a otro policía.
     * Así se garantiza que cada policía tenga una única arma y cada arma un único policía.
     */

    /**
     * Paso 7 - Conectar los objetos entre si
     *          asignarArma
     */
    public void asignarArma(Arma arma) {
        if (arma == null) {
            throw new IllegalArgumentException("El arma no puede ser null.");
        }
        if (this.arma != null) {
            throw new IllegalStateException("El policía " + getNombreCompletoYLegajo()
                    + " ya tiene un arma asignada.");
        }
        if (arma.getPolicia() != null) {
            throw new IllegalStateException("El arma " + arma.getMarca()
                    + " ya está asignada a " + arma.getPolicia().getNombreCompletoYLegajo() + ".");
        }
        this.arma = arma;
        arma.setPolicia(this);
    }

    /**
     * Devuelve solo nombre, apellido y legajo. Lo usa Arma para mostrar a su policía
     */
    public String getNombreCompletoYLegajo() {
        return nombre + " " + apellido + " (legajo " + legajo + ")";
    }

    /**
     * Getter y Setter de Nombre
     */
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    /**
     * Getter y Setter de Apellido
     */
    public String getApellido() { return apellido; }
    public void setApellido(String apellido) { this.apellido = apellido; }

    /**
     * Getter y Setter de Legajo
     */
    public int getLegajo() { return legajo; }
    public void setLegajo(int legajo) { this.legajo = legajo; }

    /**
     * Getter y Setter de Escuadron
     */
    public Escuadron getEscuadron() { return escuadron; }
    // Se usa desde Escuadron.agregarPolicia(...)
    public void setEscuadron(Escuadron escuadron) { this.escuadron = escuadron; }

    public Arma getArma() { return arma; }
    // No hay setArma público: el arma se asigna solo con asignarArma(...) .

    @Override
    public String toString() {
        return "Policia{nombre='" + nombre + "', apellido='" + apellido + "', legajo=" + legajo + "}";
    }
}
