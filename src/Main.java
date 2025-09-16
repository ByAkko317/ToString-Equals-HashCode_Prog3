import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        //tp 2

        Estudiante estudiante1 = new Estudiante("Pablo",24,"Programacion");
        Estudiante estudiante2 = new Estudiante("Pablo",24,"Programacion");
        Estudiante estudiante3 = new Estudiante("Rhonda",22,"Animacion y diseño digital");
        Estudiante estudiante4 = new Estudiante("Lucas",19,"Salvavidas");
        Estudiante estudiante5 = new Estudiante("Emiliano",24,"Programacion");
        Estudiante estudiante6 = new Estudiante("Giuliana",21,"Programacion");

        List<Persona> estudiantes = new ArrayList<>();
        estudiantes.add(estudiante1);
        estudiantes.add(estudiante2);
        estudiantes.add(estudiante3);
        estudiantes.add(estudiante4);
        estudiantes.add(estudiante5);
        estudiantes.add(estudiante6);

        //System.out.println(estudiantes);
        //estudiantes.forEach(System.out::println); alternativa, metodo de lista?
        estudiantes.forEach(System.out::println);


        //tp 3 con clase curso

        Curso curso1 = new Curso("Laboratorio");
        curso1.agregarEstudiante(estudiante1);
        curso1.agregarEstudiante(estudiante5);
        curso1.agregarEstudiante(estudiante6);

        System.out.println(curso1);

        //tp 4
        List<Producto> lista = new ArrayList<>();

        Producto p1 = new Producto("A1", "Monitor", 1500.0);
        Producto p2 = new Producto("B2", "Teclado", 500.0);
        Producto p3 = new Producto("A1", "Pantalla", 2000.0); // mismo código que p1

        // Agregar p1
        if (!lista.contains(p1)) {
            lista.add(p1);
        }

        // Agregar p2
        if (!lista.contains(p2)) {
            lista.add(p2);
        }

        // Intentar agregar p3 (mismo código que p1, no debería entrar)
        if (!lista.contains(p3)) {
            lista.add(p3);
        }

        // Mostrar lista final
        for (Producto p : lista) {
            System.out.println(p);
        }

        //tp 5

        Set<Producto> productos = new HashSet<>();

        Producto p4 = new Producto("C3", "Mouse", 300.0);
        Producto p5 = new Producto("B2", "Teclado Gamer", 800.0); // mismo código que p2

        productos.add(p1);
        productos.add(p2);
        productos.add(p3);
        productos.add(p4);
        productos.add(p5);

        System.out.println("Lista de productos en HashSet:");
        for (Producto p : productos) {
            System.out.println(p);
        }
    }
}