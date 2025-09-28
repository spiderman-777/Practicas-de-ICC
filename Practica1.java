public class Practica1 {

    public static void main(String[] args) {
        
    // Declarar variables de tipo primitivo en una clase llamada Practica1

    String Película = "Minions";

    int  Añodeestreno = 2015;
    short Duracion = 91;
    char Clasificacion = 'A';
    float Precio = 60.5f;
    double Calificacion = 7.4;
    boolean Disponibilidad = true;

    // Calcular el precio final de la renta aplicando el iva

    double iva = 0.16;
    double PrecioFinal = Precio + (Precio * iva);

    // Descuento del 10% si la película tiene mas de 10 años de estreno

    var AñoActual = 2025;

    var Descuento = ((AñoActual - Añodeestreno >= 10) ? PrecioFinal * 0.10 : 0);
    var PrecioConDescuento = PrecioFinal - Descuento;

    // Imprimir los resultados en consola

    System.out.println("El año de estreno es: " + Añodeestreno);
    System.out.println("La duración de la película es: " + Duracion + " minutos");
    System.out.println("La clasificación de la película es: " + Clasificacion);
    System.out.println("El precio de la renta es: $" + Precio);
    System.out.println("El precio final con IVA es: $" + PrecioFinal);
    System.out.println("El descuento aplicado es: $" + Descuento);
    System.out.println("El precio con descuento es: $" + PrecioConDescuento);

    }

}

