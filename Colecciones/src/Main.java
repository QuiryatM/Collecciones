//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        //ARRAYLIST
        ListaTareas tareas = new ListaTareas();
        tareas.agregarTareas("Buscar taladro");
        tareas.agregarTareas("Armar el closet");
        tareas.agregarTareas("Arreglar la oficina");


        tareas.mostrarTareas();

        System.out.println("==================================");


        //HASHSET
        ColeccionLibros libros = new ColeccionLibros();
        libros.agregarLibros("Las crónicas de Narnia");
        libros.agregarLibros("Atrapados");
        libros.agregarLibros("Escuela de Frikis");

        libros.mostrarLibros();

        System.out.println("==================================");











    }
}