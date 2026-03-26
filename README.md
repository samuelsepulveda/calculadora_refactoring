# Calculadora de Consola con Refactorizacion Progresiva

## Resumen ejecutivo del caso

Este repositorio presenta un caso docente en Java y Maven que muestra la evolucion progresiva de una calculadora de consola entre dos numeros. El recorrido parte desde una solucion minima que solo funciona y finaliza en una version con validaciones, manejo de excepciones y pruebas unitarias con JUnit 5.

## Motivacion pedagogica

El objetivo es enseñar refactorizacion de forma gradual, visible y razonada. En lugar de saltar de inmediato a una solucion completamente orientada a objetos, el caso mantiene una sola clase principal por decision pedagogica para que cada mejora pueda observarse con claridad.

## Descripcion breve de la calculadora

La aplicacion solicita dos numeros y una operacion basica (`+`, `-`, `*`, `/`). Luego calcula el resultado y lo muestra por consola.

## Resumen de los 5 refactorings

1. `refactoring-1-caso-inicial`: version basica con toda la logica concentrada en `main`.
2. `refactoring-2-extraccion-metodos`: mejora de nombres y extraccion de metodos sin cambiar la logica esencial.
3. `refactoring-3-validaciones`: validacion de numeros, operacion y division por cero.
4. `refactoring-4-excepciones`: manejo centralizado de errores con `try`, `catch` y cierre correcto del `Scanner`.
5. `refactoring-5-pruebas-junit`: integracion de JUnit 5 para probar la logica de negocio.

## Estructura de ramas del repositorio

- `refactoring-1-caso-inicial`
- `refactoring-2-extraccion-metodos`
- `refactoring-3-validaciones`
- `refactoring-4-excepciones`
- `refactoring-5-pruebas-junit`
- `master`: version final basada en la etapa 5

## Instrucciones para compilar y ejecutar

```bash
mvn compile
mvn exec:java -Dexec.mainClass="cl.ufro.calculadora.CalculadoraConsola"
```

## Instrucciones para ejecutar las pruebas

```bash
mvn test
```

## Documentacion

La explicacion completa del caso, sus objetivos y el recorrido de refactorizacion esta disponible en la guia pedagogica del proyecto.

Referencia principal: [docs/guia-refactorizacion-calculadora.md](/Users/ssc-ufro/IdeaProjects/calculadora_refactoring/docs/guia-refactorizacion-calculadora.md)

## Evolucion futura hacia una solucion 100% POO y Clean Code

Este caso no busca ser la solucion final ideal, sino un puente didactico. La evolucion natural posterior seria separar responsabilidades en varias clases, introducir servicios y validadores especificos, encapsular reglas de negocio y acercarse a una arquitectura mas alineada con POO y Clean Code.

## Publicacion en GitHub

Si aun no existe un remoto configurado, el repositorio queda listo para que luego ejecutes:

```bash
git remote add origin <URL_DEL_REPOSITORIO>
git push -u origin master
git push origin refactoring-1-caso-inicial
git push origin refactoring-2-extraccion-metodos
git push origin refactoring-3-validaciones
git push origin refactoring-4-excepciones
git push origin refactoring-5-pruebas-junit
```
