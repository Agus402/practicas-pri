public class Basics {
    public int instanceField = 5;
    public static int staticField = 10;
    public final String CONSTANT = "CONST";

    public Basics() {
        // Constructor
    }

    public void instanceMethod() {
        System.out.println("Instance method: instanceField=" + instanceField);
    }

    public static void staticMethod() {
        System.out.println("Static method: staticField=" + staticField);
    }

    public int add(int a, int b) {
        return a + b;
    }

    public static void demo() {
        System.out.println("=== Basics Demo ===");

        // Variables
        int num = 7;
        String text = "Hola";
        System.out.println("Variables: num=" + num + ", text=" + text);

        // Arreglo
        int[] arr = {1, 2, 3};
        System.out.print("Array: ");
        for (int v : arr) System.out.print(v + " ");
        System.out.println();

        // Lista (colecciones)
        java.util.List<String> list = new java.util.ArrayList<>();
        list.add("uno");
        list.add("dos");
        System.out.println("List: " + list);

        // Bucle
        System.out.print("For loop: ");
        for (int i = 0; i < 3; i++) System.out.print(i + " ");
        System.out.println();

        // Condicional if/else
        if (num > 5) System.out.println("num es mayor que 5"); else System.out.println("num <= 5");

        // Sentencia switch
        switch (text) {
            case "Hola":
                System.out.println("Saludo detectado");
                break;
            default:
                System.out.println("Otro texto");
        }

        // Bloque try/catch
        try {
            int r = divide(10, 0);
            System.out.println("División: " + r);
        } catch (ArithmeticException e) {
            System.out.println("Capturada ArithmeticException: " + e.getMessage());
        }

        // Lanzar y capturar excepción
        try {
            checkPositive(-1);
        } catch (IllegalArgumentException e) {
            System.out.println("Capturada IllegalArgumentException: " + e.getMessage());
        }

        // Herencia
        Parent p = new Parent();
        Child c = new Child();
        p.speak();
        c.speak();

        // Interfaz (implementación anónima)
        Greeter greeter = new Greeter() {
            public void greet() { System.out.println("Hola desde Greeter"); }
        };
        greeter.greet();

        // Enumeración (enum)
        System.out.println("Enum example: " + Day.MONDAY);

        // Genéricos
        java.util.List<Integer> numbers = java.util.Arrays.asList(1, 2, 3);
        System.out.println("Suma genérica: " + sumList(numbers));

        // Streams y Lambdas (simple)
        java.util.List<String> upper = new java.util.ArrayList<>();
        for (String s : list) upper.add(s.toUpperCase());
        System.out.println("Upper: " + upper);

        // Mostrar métodos y campos
        Basics b = new Basics();
        b.instanceMethod();
        Basics.staticMethod();

        System.out.println("=== End Basics Demo ===");
    }

    public static int divide(int a, int b) {
        return a / b;
    }

    public static void checkPositive(int x) {
        if (x <= 0) throw new IllegalArgumentException("El número debe ser positivo");
    }

    public static class Parent {
        public void speak() { System.out.println("Padre hablando"); }
    }

    public static class Child extends Parent {
        @Override // Override se usa para sobreescribir el metodo de la clase que está heredando
        public void speak() { System.out.println("Hijo hablando (sobreescribe a la clase Parent)"); }
    }

    public interface Greeter { void greet(); }

    public enum Day { MONDAY, TUESDAY, WEDNESDAY }

    public static <T extends Number> double sumList(java.util.List<T> list) {
        double s = 0.0;
        for (T n : list) s += n.doubleValue();
        return s;
    }
}
