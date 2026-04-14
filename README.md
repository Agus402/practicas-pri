# Ejercicios básicos de Java

Estos ejercicios están pensados para practicar los conceptos básicos mostrados en `src/Basics.java`.

Ejercicios fáciles

1) Variables y tipos
   - Declara variables de tipo `int`, `double`, `boolean` y `String`.
   - Imprime sus valores y combina texto y números en la salida.

2) Operadores y condicionales
   - Escribe un método que reciba la edad y devuelva si la persona es mayor de edad.
   - Usa `if/else` para mostrar mensajes distintos.

3) Bucles
   - Crea un método que imprima los números del 1 al 10 usando `for`.
   - Escribe otro que sume los elementos de un arreglo con `for-each`.

4) Arrays y colecciones
   - Crea un arreglo de `int` con 5 valores y ordena los valores manualmente.
   - Usa una `ArrayList<String>` para almacenar nombres y recórrela.

5) Métodos y retorno
   - Implementa un método `int add(int a, int b)` que devuelva la suma.
   - Llámalo desde `main` y muestra el resultado.

6) Excepciones
   - Modifica `divide(int a, int b)` para lanzar una `IllegalArgumentException` cuando `b==0`.
   - Maneja la excepción con `try/catch` en `main` e imprime un mensaje amigable.

7) Clases y objetos
   - Crea una clase `Persona` con `nombre` y `edad`, constructor y método `presentarse()` que imprima presentación.
   - Instancia dos `Persona` en `main` y llama a `presentarse()`.

8) Herencia e interfaces
   - Usa `Parent` y `Child` como ejemplo: añade un campo y un método nuevo en `Child`.
   - Crea una interfaz `Trabajador` con `trabajar()` y haz que `Persona` la implemente.

9) Enum y genéricos
   - Añade un `enum` con al menos 3 valores y úsalo en una condición `switch`.
   - Crea un método genérico que acepte `List<T>` y devuelva el primer elemento.

10) Mini-proyecto (opcional)
    - Implementa una clase `Agenda` que guarde `Persona` en una lista y permita buscar por nombre.
    - Añade métodos `agregar`, `buscar` y `eliminar`.

Pistas
- Divide cada ejercicio en métodos pequeños.
- Compila frecuentemente para detectar errores pronto.
- Si te atascas, añade `System.out.println` para depurar valores.

