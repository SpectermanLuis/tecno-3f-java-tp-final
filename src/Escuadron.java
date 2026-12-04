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


    // Listar todos los policías del escuadrón
    public void listarPolicias() {

        System.out.println("\n================ LISTADO DE POLICIAS ================");

        System.out.printf("%-25s %-25s %-15s%n",
                "NOMBRE", "APELLIDO", "LEGAJO");

        System.out.println("----------------------------------------------------------------");

        for (Policia policia : policias) {

            System.out.printf("%-25s %-25s %-15d%n",
                    policia.getNombre(),
                    policia.getApellido(),
                    policia.getLegajo());
        }

        System.out.println("================================================================");
    }

    public void listarArmas() {

        System.out.println("\n================ LISTADO DE ARMAS DEL ESCUADRON ================");

        System.out.printf("%-18s %-10s %-12s %-15s %-20s%n",
                "MARCA", "CALIBRE", "CAPACIDAD", "ESTADO", "POLICIA");

        System.out.println("--------------------------------------------------------------------------");

        for (Arma arma : armas) {

            String nombrePolicia = "Sin asignar";

            if (arma.getPolicia() != null) {
                nombrePolicia = arma.getPolicia().getNombre()
                        + " " + arma.getPolicia().getApellido();
            }

            System.out.printf("%-18s %-10.2f %-12d %-15s %-20s%n",
                    arma.getMarca(),
                    arma.getCalibre(),
                    arma.getCapacidadMuniciones(),
                    arma.getEstado(),
                    nombrePolicia);
        }

        System.out.println("==========================================================================");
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
