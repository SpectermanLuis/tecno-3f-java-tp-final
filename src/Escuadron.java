/**
 * Paso 6 - Crear la clase Escuadron
 */

import java.util.ArrayList;

public class Escuadron {

    private String nombre;
    private String comisaria;
    private ArrayList<Policia> policias;
    private ArrayList<Arma> armas;

    public Escuadron(String nombre, String comisaria) {
        this.nombre = nombre;
        this.comisaria = comisaria;
        this.policias = new ArrayList<>();
        this.armas = new ArrayList<>();
    }


    /**
     * Paso 7 - Conectar los objetos entre si
     *          agregarPolicia
     *          agregarArma
     */
    /** Agrega el policía y actualiza ambos lados de la relación. No permite duplicados. */
    public void agregarPolicia(Policia p) {
        if (p == null || policias.contains(p)) {
            return;
        }
        policias.add(p);
        p.setEscuadron(this);
    }

    /** Agrega un arma al escuadrón (puede estar sin asignar). No permite duplicados. */
    public void agregarArma(Arma a) {
        if (a == null || armas.contains(a)) {
            return;
        }
        armas.add(a);
    }

    public int cantidadIntegrantes() {
        return policias.size();
    }

    /** Muestra cada arma y el policía al que corresponde, o "Sin asignar". */

    public void listarArmas() {
        System.out.println("--- Armamento del Escuadrón " + nombre + " (" + comisaria + ") ---");
        for (Arma a : armas) {
            System.out.println(a.toString());
        }
    }

    public int cantidadArmasEnCondiciones() {
        int contador = 0;
        for (Arma a : armas) {
            if (a.estaEnCondiciones()) {
                contador++;
            }
        }
        return contador;
    }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getComisaria() { return comisaria; }
    public void setComisaria(String comisaria) { this.comisaria = comisaria; }

    // Se devuelven copias para no exponer las listas internas (encapsulamiento).
    public ArrayList<Policia> getPolicias() { return new ArrayList<>(policias); }
    public ArrayList<Arma> getArmas() { return new ArrayList<>(armas); }

    @Override
    public String toString() {
        return "Escuadron{nombre='" + nombre + "', comisaria='" + comisaria
                + "', integrantes=" + policias.size() + ", armas=" + armas.size() + "}";
    }
}
