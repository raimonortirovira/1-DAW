public class Entrada {

    public static void main(String[] args) {
        System.out.println("Ejecucion de metodos");
        // La llamada coincide con la definición: espera un String.
        saludar("Borja");

        // La llamada coincide con la definición: no espera argumentos.
        despedir( "Manu");
    }

    // Definición del método saludar: espera un parámetro String.
    public static void saludar(String data) {
        System.out.println("Hola " + data);
    }

    // Definición del método despedir: no espera ningún parámetro.
    public static void despedir(String data) {
        System.out.println("Hasta Luego " +data);
    }
}
