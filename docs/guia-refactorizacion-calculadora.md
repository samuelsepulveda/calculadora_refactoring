# Guia de Refactorizacion Progresiva de una Calculadora de Consola

## 1. Presentacion del caso

Este caso de estudio muestra como una aplicacion muy simple puede transformarse paso a paso en una solucion mas clara, robusta y comprobable. El ejemplo utiliza una calculadora de consola en Java con Maven, centrada en cuatro operaciones basicas entre dos numeros.

## 2. Objetivos de aprendizaje

- Comprender por que un programa que funciona no siempre esta bien diseñado.
- Observar como mejorar legibilidad y mantenibilidad de manera incremental.
- Introducir validaciones sin caer en sobreingenieria.
- Incorporar manejo de errores y excepciones de forma progresiva.
- Aprender a preparar logica para pruebas unitarias con JUnit 5.

## 3. Contexto metodologico

La propuesta mantiene una sola clase principal por decision pedagogica. Esa restriccion no representa la solucion final ideal, pero permite enfocar la atencion en los cambios puntuales de cada etapa. El valor del caso esta en hacer visible el proceso, no en saltar directamente a una version completamente orientada a objetos.

## 4. Caso inicial

La primera version concentra lectura, seleccion de operacion, calculo y salida en `main`. Usa nombres breves como `a`, `b`, `op` y `sc`. No valida entradas, no trata la division por cero y no esta preparada para pruebas.

## 5. Analisis del caso inicial

Los problemas del caso base son tipicos en etapas tempranas de aprendizaje:

- Todo esta concentrado en `main`, lo que dificulta seguir el flujo.
- Los nombres no comunican intencion con claridad.
- No existe control real sobre errores de entrada.
- La division por cero no esta tratada pedagógicamente.
- La logica no puede probarse de forma aislada.

## 6. Primera refactorizacion

La rama `refactoring-2-extraccion-metodos` introduce una mejora de legibilidad. Se renombran variables para hacerlas expresivas y se extraen metodos basicos para separar bienvenida, lectura, calculo y salida.

Mejoras introducidas:

- Mayor claridad de nombres.
- Flujo principal mas corto.
- Primera separacion de responsabilidades.

Conceptos involucrados:

- nombres expresivos;
- extraccion de metodos;
- legibilidad del flujo.

## 7. Segunda refactorizacion

La rama `refactoring-3-validaciones` agrega robustez basica sin abandonar la decision de mantener una sola clase. Se valida que la entrada numerica sea correcta, se controla que la operacion pertenezca al conjunto permitido y se evita la division por cero.

Mejoras introducidas:

- validacion de entrada numerica;
- validacion explicita de operacion;
- control de una regla aritmetica critica;
- uso de constantes para evitar literales dispersos.

Conceptos involucrados:

- validacion de datos;
- flujo principal legible;
- reduccion de errores frecuentes;
- primeros pasos hacia Clean Code.

## 8. Tercera refactorizacion

La rama `refactoring-4-excepciones` reorganiza el tratamiento de fallos. La aplicacion encapsula su flujo principal en un bloque `try`, captura errores de validacion, errores aritmeticos y una excepcion general como respaldo. Ademas, el `Scanner` se cierra correctamente en `finally`.

Mejoras introducidas:

- manejo de errores mas claro y centralizado;
- mensajes diferenciados segun el tipo de problema;
- cierre correcto de recursos.

Conceptos involucrados:

- excepciones checked y unchecked en contexto practico;
- `try`, `catch`, `finally`;
- responsabilidad explicita sobre errores.

## 9. Cuarta refactorizacion

La rama `refactoring-5-pruebas-junit` habilita pruebas unitarias sobre la logica de negocio sin cambiar la esencia del caso. Se integra JUnit 5 en Maven y se exponen de forma controlada algunos metodos estaticos para probar operaciones y validaciones.

Mejoras introducidas:

- verificacion automatizada de la logica;
- deteccion temprana de regresiones;
- mayor confianza para futuros cambios.

Conceptos involucrados:

- pruebas unitarias;
- aserciones;
- casos felices y casos de error;
- soporte de Maven para testing.

## 10. Quinta etapa con pruebas unitarias

En esta etapa final se cubren, al menos, los siguientes escenarios:

- suma;
- resta;
- multiplicacion;
- division;
- division por cero;
- operacion invalida;
- validacion de operacion.

La aplicacion sigue siendo simple y mantiene una sola clase principal, pero ahora cuenta con una base minima de calidad para evolucionar con menos riesgo.

## 11. Comparacion global del proceso

El caso avanza desde una solucion monolitica e improvisada hacia una version mas clara y segura. No se trata de una transformacion brusca, sino de una secuencia de decisiones pequenas y justificadas:

- primero se mejora la lectura del codigo;
- luego se introducen controles de entrada;
- despues se formaliza el manejo de errores;
- finalmente se incorporan pruebas automatizadas.

## 12. Sintesis de aprendizajes

El principal aprendizaje es que refactorizar no significa reescribir todo. Una mejora bien orientada puede empezar con nombres claros y metodos pequenos, continuar con validaciones y culminar en pruebas automatizadas. Cada paso agrega valor sin perder continuidad con el anterior.

## 13. Lo que todavia falta por venir

Aunque la version final es mas solida que la inicial, todavia no representa una arquitectura plenamente desacoplada. Persisten decisiones intencionales de simplificacion, especialmente la permanencia de una sola clase principal.

## 14. Proyeccion hacia una solucion 100% POO y Clean Code

Una evolucion futura podria separar la logica de calculo, la validacion, la interaccion por consola y el manejo de errores en clases distintas. Tambien seria razonable introducir enums para las operaciones, servicios especificos, pruebas mas completas y una organizacion mas alineada con principios SOLID y Clean Code.

## 15. Actividades sugeridas de autoaprendizaje

1. Crear una nueva rama donde cada operacion se encapsule en una clase propia.
2. Reemplazar los simbolos de operacion por un `enum`.
3. Agregar pruebas parametrizadas para reducir duplicacion.
4. Incorporar soporte para mas operaciones, como potencia o modulo.
5. Separar la logica de consola de la logica de negocio.

## 16. Cierre

Este repositorio busca enseñar que el buen diseño no aparece de golpe. Se construye mediante decisiones graduales, visibles y justificadas. Por eso el caso mantiene una sola clase durante el recorrido principal: la prioridad es que el estudiante observe con nitidez como evoluciona el codigo antes de avanzar hacia una solucion plenamente orientada a objetos y mas alineada con Clean Code.
