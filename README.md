# TP Final – Sistema de gestión de personal y armamento policial

# Curso de Java Inicial · Tecno3F · Municipalidad de Tres de Febrero
 
#  AÑO 2026

## ALUMNO : SPECTERMAN LUIS OMAR     

## DNI :  14.620.696


## Contexto

La policía de Tres de Febrero necesita un sistema para administrar su personal, organizado en escuadrones, y las armas que se les asignan. En este trabajo final vas a modelar ese sistema en Java aplicando clases, constructores, encapsulamiento, herencia, clases abstractas, enum, Comparable y colecciones.

La consigna está organizada en pasos. Te recomendamos resolverlos en orden y probar cada uno antes de pasar al siguiente.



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

## Decisiones de diseño

- **Asignación de armas (Paso 7):** `Policia.asignarArma(arma)` actualiza ambos lados de la relación y **rechaza** la asignación lanzando `IllegalStateException` si el policía ya tiene un arma o si el arma ya pertenece a otro policía. Así se cumple que cada policía tiene una única arma y cada arma un único policía. No hay `setArma()` público en `Policia` para que la relación solo se modifique por ese método.
- **Recursión infinita:** `Arma.toString()` muestra del policía solo nombre, apellido y legajo (`getNombreCompletoYLegajo()`), o "Sin asignar". `Policia.toString()` no imprime el arma.
- **Validación de nivel:** `ArmaLarga` valida el rango 1-5 tanto en el constructor como en `setNivel()`, lanzando `IllegalArgumentException`.
- **Comparable:** `compareTo` usa `Integer.compare(this.nivel, otra.nivel)`; mayor nivel = arma mayor.
- **Encapsulamiento:** todos los atributos son privados; `Escuadron` devuelve copias de sus listas.
- `agregarPolicia` y `agregarArma` ignoran `null` y duplicados.

