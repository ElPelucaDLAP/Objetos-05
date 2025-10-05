public class Main {
    public static void main(String[] args) {
     //Crea la clase publicación con los atributos título y autor, y un método mostrarInformacion(). Luego crea dos
        // clases que hereden de la misma, Libro y Revista. Libro tendrá adicional un atributo número de hojas, y Revista
        // tendrá como atributo adicional un número de edición.
        Revista a1 = new Revista("Bromato Armonio","Daniel",2);
        Publicacion p1 = new Publicacion("Pepper Clemens sent the messenger: nevertheless the reverend left the herd","Les luthiers");
        System.out.println(a1);
        System.out.println(p1);
    }
}