public class App {
    public static void main(String[] args) throws Exception {
        // System.out.println("App starting...");
        // Basics.demo();
        // System.out.println("App finished.");

        Persona persona = new Persona();

        persona.nombre = "Pepe";
        
        persona.apellido = "Argento";

        System.out.println("El nombre de la persona es: " + persona.nombre);

        System.out.println("El apellido de la persona es: " + persona.apellido);
        
        Vehiculo autoVehiculo = new Vehiculo();

        autoVehiculo.marca = "ford";

        autoVehiculo.modelo = "fiesta";

        // autoVehiculo.patente = "76TSA2"; Esto va a tirar error porque el atributo es privado

        System.out.println("La marca del vehiculo es :" + autoVehiculo.marca);
        System.out.println("El modelo del vehiculo es :" + autoVehiculo.modelo);

        // ------------------------

        Articulo celularArticulo = new Articulo();

        celularArticulo.asgnarmodelo(" A17");

        celularArticulo.asignarMarca("Samsung");

        // System.out.print(celularArticulo.marca); Al ser un atributo privado, no podemos leerlo u obtenerlo
        // sin un metodo dedicado



    }
}
