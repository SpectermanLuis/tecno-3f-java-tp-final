import java.util.ArrayList;

public class Main {

    public static void main(String[] args) {

        // 1. Escuadrón con 4 policías
        Escuadron escuadron = new Escuadron("Halcón", "Comisaría 1ra Caseros");

        Policia p1 = new Policia("Juan", "Pérez", 1001);
        Policia p2 = new Policia("María", "Gómez", 1002);
        Policia p3 = new Policia("Carlos", "López", 1003);
        Policia p4 = new Policia("Lucía", "Fernández", 1004);

        escuadron.agregarPolicia(p1);
        escuadron.agregarPolicia(p2);
        escuadron.agregarPolicia(p3);
        escuadron.agregarPolicia(p4);

        // 2. Dos armas cortas y dos largas, con distintos estados y calibres
        ArmaCorta glock = new ArmaCorta("Glock 17", 9, 17, 50, EstadoArma.EN_USO, false);
        ArmaCorta bersa = new ArmaCorta("Bersa Thunder 380", 9.65, 15, 250, EstadoArma.EN_MANTENIMIENTO, true);
        ArmaLarga fal = new ArmaLarga("FN FAL", 7.62, 20, 600, EstadoArma.EN_USO, true,
                "Intervenciones de alto riesgo", 4);
        ArmaLarga escopeta = new ArmaLarga("Mossberg 500", 18.5, 8, 40, EstadoArma.NUEVA, true,
                "Control de disturbios", 2);

        // 3. Asignar armas (bersa queda sin asignar) y agregar todo al escuadrón
        p1.asignarArma(glock);
        p2.asignarArma(fal);
        p3.asignarArma(escopeta);
        // p4 queda sin arma y la Bersa queda "Sin asignar"

        escuadron.agregarArma(glock);
        escuadron.agregarArma(bersa);
        escuadron.agregarArma(fal);
        escuadron.agregarArma(escopeta);

        // 4. Mostrar resultados
        System.out.println("=== " + escuadron + " ===");
        System.out.println("Cantidad de integrantes: " + escuadron.cantidadIntegrantes());
        System.out.println();

        escuadron.listarArmas();
        System.out.println();

        System.out.println("Armas en condiciones de ser usadas: " + escuadron.cantidadArmasEnCondiciones());
        System.out.println();

        System.out.println("¿Las armas cortas pueden disparar a más de 200 m?");
        ArrayList<ArmaCorta> cortas = new ArrayList<>();
        cortas.add(glock);
        cortas.add(bersa);
        for (ArmaCorta c : cortas) {
            System.out.println("  - " + c.getMarca() + " (alcance " + c.getAlcanceMetros() + " m): "
                    + (c.puedeDispararAMasDe200m() ? "Sí" : "No"));
        }
        System.out.println();

        System.out.println("Comparación de armas largas:");
        int resultado = fal.compareTo(escopeta);
        System.out.println("  fal.compareTo(escopeta) = " + resultado);
        if (resultado > 0) {
            System.out.println("  " + fal.getMarca() + " (nivel " + fal.getNivel() + ") es MAYOR que "
                    + escopeta.getMarca() + " (nivel " + escopeta.getNivel() + ")");
        } else if (resultado < 0) {
            System.out.println("  " + fal.getMarca() + " es MENOR que " + escopeta.getMarca());
        } else {
            System.out.println("  Ambas armas tienen el mismo nivel");
        }
        System.out.println();

        System.out.println("Detalle (toString) sin recursión infinita:");
        System.out.println("  " + glock);
        System.out.println("  " + bersa);
        System.out.println("  " + p1);
        System.out.println();

        // 5. Casos de error
        System.out.println("=== Casos de error ===");

        try {
            new ArmaLarga("Rifle X", 5.56, 30, 500, EstadoArma.NUEVA, true, "Prueba", 7);
        } catch (IllegalArgumentException e) {
            System.out.println("Error esperado (nivel 7): " + e.getMessage());
        }

        try {
            p4.asignarArma(glock); // la Glock ya es de Juan Pérez
        } catch (IllegalStateException e) {
            System.out.println("Error esperado (arma ya asignada): " + e.getMessage());
        }

        try {
            p1.asignarArma(bersa); // Juan Pérez ya tiene arma
        } catch (IllegalStateException e) {
            System.out.println("Error esperado (policía con arma): " + e.getMessage());
        }

        // Caso válido: la Bersa libre se asigna a Lucía, que no tenía arma
        p4.asignarArma(bersa);
        System.out.println();
        System.out.println("Luego de asignar la Bersa a Lucía Fernández:");
        escuadron.listarArmas();
    }
}
