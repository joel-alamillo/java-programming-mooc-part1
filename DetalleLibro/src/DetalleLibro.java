public class DetalleLibro {
    static void main() {
        //detalle de un libro
        String tituloLibro = "El señor de los anillos";
        int anioPublicacion = 2025;
        boolean disponible = true;
        double precio = 550;


        System.out.println(tituloLibro);
        System.out.println("año de publicación: " + anioPublicacion);
        System.out.println("esta disponible? " + disponible);
        System.out.println("precio: "+ precio);

        //modificar el titulo de libro
        tituloLibro = "El Señor de los Anillos";
        System.out.println("Nuevo título: " + tituloLibro);
    }
}