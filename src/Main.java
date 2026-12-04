import java.util.ArrayList;

public class Main {

    public static void main(String[] args) {

        /**
         *  Paso 8 - Probar todo
                 Creá una clase Main que, como mínimo:
                      1.	Cree 1 escuadrón con 4 policías.

                      2.	Cree 2 armas cortas y 2 armas largas,
                            con distintos estados y calibres, y deje 1 arma sin asignar.

                      3.	Asigne las armas a los policías y agregue todo al escuadrón.

                      4.	Muestre por consola:
                           	La cantidad de integrantes del escuadrón.
                            El listado de armas con el policía correspondiente.
                           	La cantidad de armas en condiciones de ser usadas.
                            Si cada arma corta puede disparar a más de 200 m.
                            El resultado de comparar dos armas largas.
                      5.	Pruebe al menos un caso de error (por ejemplo, un arma larga con nivel 7).
         */

        // 1. Escuadrón con 4 policías
        Escuadron escuadron = new Escuadron("Halcón", "Comisaría 1ra Caseros");

        // Policia poli1 = new Policia("Juan", "Pérez", 1001);
        // Policia poli2 = new Policia("María", "Gómez", 1002);
        // Policia poli3 = new Policia("Carlos", "López", 1003);
        // Policia poli4 = new Policia("Lucía", "Fernández", 1004);

        Policia poli1 = new Policia("Juan", "Moreira", 1001);
        Policia poli2 = new Policia("María", "Perez", 1002);
        Policia poli3 = new Policia("Esteban", "Quito", 1003);
        Policia poli4 = new Policia("Cecilia", "Gomez", 1004);


        escuadron.agregarPolicia(poli1);
        escuadron.agregarPolicia(poli2);
        escuadron.agregarPolicia(poli3);
        escuadron.agregarPolicia(poli4);

        // 2. Dos armas cortas y dos largas, con distintos estados y calibres
        ArmaCorta glock = new ArmaCorta("Glock 17", 9, 17, 50, EstadoArma.EN_USO, false);
        ArmaCorta bersa = new ArmaCorta("Bersa Thunder 380", 9.65, 15, 250, EstadoArma.EN_MANTENIMIENTO, true);
        ArmaLarga fal = new ArmaLarga("FN FAL", 7.62, 20, 600, EstadoArma.EN_USO, true,
                "Intervenciones de alto riesgo", 4);
        ArmaLarga escopeta = new ArmaLarga("Mossberg 500", 18.5, 8, 40, EstadoArma.NUEVA, true,
                "Control de disturbios", 2);

        // 3. Asignar armas (bersa queda sin asignar) y agregar todo al escuadrón
        poli1.asignarArma(glock);
        poli2.asignarArma(fal);
        poli3.asignarArma(escopeta);
        // poli4 queda sin arma y la Bersa queda "Sin asignar"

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
        System.out.println("  " + poli1);
        System.out.println();

        // 5. Casos de error
        System.out.println("=== Casos de error ===");

        try {
            new ArmaLarga("Rifle X", 5.56, 30, 500, EstadoArma.NUEVA, true, "Prueba", 7);
        } catch (IllegalArgumentException e) {
            System.out.println("Error esperado (nivel 7): " + e.getMessage());
        }

        try {
            poli4.asignarArma(glock); // la Glock ya es de Juan Moreira
        } catch (IllegalStateException e) {
            System.out.println("Error esperado (arma ya asignada): " + e.getMessage());
        }

        try {
            poli1.asignarArma(bersa); // Juan Moreira ya tiene arma
        } catch (IllegalStateException e) {
            System.out.println("Error esperado (policía con arma): " + e.getMessage());
        }

        // Caso válido: la Bersa libre se asigna a Cecilia, que no tenía arma
        poli4.asignarArma(bersa);
        System.out.println();
        System.out.println("Luego de asignar la Bersa a Cecilia Gomez:");
        escuadron.listarArmas();
    }
}
