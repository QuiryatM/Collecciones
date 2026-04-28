import java.util.HashSet;
import java.util.Set;

public class ColeccionLibros {

    Set<String> libros = new HashSet<>();


    public void agregarLibros(String libro){
        libros.add(libro);
        System.out.println("Has agregado: " + libro);
    }

    public void mostrarLibros(){
        System.out.println("Tareas: " + libros.size());

        for (String i: libros) {
            System.out.println("-" + i);
        }
    }

}
