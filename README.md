# TP Final – Sistema de gestión de personal y armamento policial

Curso de Java Inicial · Tecno3F · Municipalidad de Tres de Febrero

## Estructura

```
src/
├── EstadoArma.java   enum: NUEVA, EN_MANTENIMIENTO, EN_USO
├── Policia.java      nombre, apellido, legajo, escuadrón y una única arma
├── Arma.java         clase abstracta + estaEnCondiciones()
├── ArmaCorta.java    hereda de Arma + puedeDispararAMasDe200m()
├── ArmaLarga.java    hereda de Arma, valida nivel 1-5, implementa Comparable
├── Escuadron.java    listas de policías y armas + funcionalidades
└── Main.java         pruebas de todo el sistema
```

## Cómo compilar y ejecutar

```bash
javac -encoding UTF-8 -d out src/*.java
java -cp out Main
```

## Decisiones de diseño

- **Asignación de armas (Paso 7):** `Policia.asignarArma(arma)` actualiza ambos lados de la relación y **rechaza** la asignación lanzando `IllegalStateException` si el policía ya tiene un arma o si el arma ya pertenece a otro policía. Así se cumple que cada policía tiene una única arma y cada arma un único policía. No hay `setArma()` público en `Policia` para que la relación solo se modifique por ese método.
- **Recursión infinita:** `Arma.toString()` muestra del policía solo nombre, apellido y legajo (`getNombreCompletoYLegajo()`), o "Sin asignar". `Policia.toString()` no imprime el arma.
- **Validación de nivel:** `ArmaLarga` valida el rango 1-5 tanto en el constructor como en `setNivel()`, lanzando `IllegalArgumentException`.
- **Comparable:** `compareTo` usa `Integer.compare(this.nivel, otra.nivel)`; mayor nivel = arma mayor.
- **Encapsulamiento:** todos los atributos son privados; `Escuadron` devuelve copias de sus listas.
- `agregarPolicia` y `agregarArma` ignoran `null` y duplicados.

## Salida del programa

```
=== Escuadron{nombre='Halcón', comisaria='Comisaría 1ra Caseros', integrantes=4, armas=4} ===
Cantidad de integrantes: 4

Armas del escuadrón Halcón (Comisaría 1ra Caseros):
  - ArmaCorta Glock 17 9.0 mm [EN_USO] -> Juan Pérez (legajo 1001)
  - ArmaCorta Bersa Thunder 380 9.65 mm [EN_MANTENIMIENTO] -> Sin asignar
  - ArmaLarga FN FAL 7.62 mm [EN_USO] -> María Gómez (legajo 1002)
  - ArmaLarga Mossberg 500 18.5 mm [NUEVA] -> Carlos López (legajo 1003)

Armas en condiciones de ser usadas: 1

¿Las armas cortas pueden disparar a más de 200 m?
  - Glock 17 (alcance 50 m): No
  - Bersa Thunder 380 (alcance 250 m): Sí

Comparación de armas largas:
  fal.compareTo(escopeta) = 1
  FN FAL (nivel 4) es MAYOR que Mossberg 500 (nivel 2)

Detalle (toString) sin recursión infinita:
  ArmaCorta{marca='Glock 17', calibre=9.0 mm, municiones=17, alcance=50 m, estado=EN_USO, policia=Juan Pérez (legajo 1001), automatica=no}
  ArmaCorta{marca='Bersa Thunder 380', calibre=9.65 mm, municiones=15, alcance=250 m, estado=EN_MANTENIMIENTO, policia=Sin asignar, automatica=sí}
  Policia{nombre='Juan', apellido='Pérez', legajo=1001}

=== Casos de error ===
Error esperado (nivel 7): Nivel inválido: 7. Debe estar entre 1 y 5.
Error esperado (arma ya asignada): El arma Glock 17 ya está asignada a Juan Pérez (legajo 1001).
Error esperado (policía con arma): El policía Juan Pérez (legajo 1001) ya tiene un arma asignada.

Luego de asignar la Bersa a Lucía Fernández:
Armas del escuadrón Halcón (Comisaría 1ra Caseros):
  - ArmaCorta Glock 17 9.0 mm [EN_USO] -> Juan Pérez (legajo 1001)
  - ArmaCorta Bersa Thunder 380 9.65 mm [EN_MANTENIMIENTO] -> Lucía Fernández (legajo 1004)
  - ArmaLarga FN FAL 7.62 mm [EN_USO] -> María Gómez (legajo 1002)
  - ArmaLarga Mossberg 500 18.5 mm [NUEVA] -> Carlos López (legajo 1003)
```
