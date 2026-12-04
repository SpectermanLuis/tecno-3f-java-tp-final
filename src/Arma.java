/**
 * Clase abstracta: no tiene sentido crear un arma que no sea corta ni larga.
 */
public abstract class Arma {

    private String marca;
    private double calibre;            // en milímetros (9 = 9 mm)
    private int capacidadMuniciones;
    private int alcanceMetros;
    private EstadoArma estado;
    private Policia policia;           // puede ser null (arma sin asignar)

    /**
     * El policía se asigna después con Policia.asignarArma(...).
     */
    public Arma(String marca, double calibre, int capacidadMuniciones, int alcanceMetros, EstadoArma estado) {
        this.marca = marca;
        this.calibre = calibre;
        this.capacidadMuniciones = capacidadMuniciones;
        this.alcanceMetros = alcanceMetros;
        this.estado = estado;
    }

    /**
     * Un arma está en condiciones si está EN_USO y su calibre es >= 9 mm.
     * Se implementa una sola vez aquí y sirve para cualquier tipo de arma.
     */
    public boolean estaEnCondiciones() {
        return estado == EstadoArma.EN_USO && calibre >= 9;
    }

    /** Devuelve nombre, apellido y legajo del policía, o "Sin asignar". */
    public String getDescripcionPolicia() {
        return policia == null ? "Sin asignar" : policia.getNombreCompletoYLegajo();
    }

    public String getMarca() { return marca; }
    public void setMarca(String marca) { this.marca = marca; }

    public double getCalibre() { return calibre; }
    public void setCalibre(double calibre) { this.calibre = calibre; }

    public int getCapacidadMuniciones() { return capacidadMuniciones; }
    public void setCapacidadMuniciones(int capacidadMuniciones) { this.capacidadMuniciones = capacidadMuniciones; }

    public int getAlcanceMetros() { return alcanceMetros; }
    public void setAlcanceMetros(int alcanceMetros) { this.alcanceMetros = alcanceMetros; }

    public EstadoArma getEstado() { return estado; }
    public void setEstado(EstadoArma estado) { this.estado = estado; }

    public Policia getPolicia() { return policia; }
    // Se usa desde Policia.asignarArma(...)
    public void setPolicia(Policia policia) { this.policia = policia; }

    /**
     * Del policía se muestran solo nombre, apellido y legajo (o "Sin asignar"),
     * sin llamar a policia.toString() para evitar recursión infinita.
     */
    @Override
    public String toString() {
        return "marca='" + marca + "', calibre=" + calibre + " mm, municiones=" + capacidadMuniciones
                + ", alcance=" + alcanceMetros + " m, estado=" + estado
                + ", policia=" + getDescripcionPolicia();
    }
}
