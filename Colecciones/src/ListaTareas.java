import java.util.ArrayList;
import java.util.List;

public class ListaTareas {

    List<String> tareas = new ArrayList<>();

    public void agregarTareas(String tarea){
        tareas.add(tarea);
        System.out.println("Has agregado: " + tarea);
    }

    public void mostrarTareas(){
        System.out.println("Tareas: " + tareas.size());

        for (String i: tareas) {
            System.out.println("-" + i);
        }
    }

    public void actualizarTareas(){


    }

}