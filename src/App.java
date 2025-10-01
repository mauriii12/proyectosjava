import java.util.Scanner;
import java.util.List;
import java.util.ArrayList;

public class App {
  public static void main(String[] args) throws Exception {

    materias programacion = new materias("Programacion", "PROG", 3, 1);
    materias ingles = new materias("Ingles", "ING", 3, 2);
    materias matematicas = new materias("Matematica", "MAT", 3, 3);

    materias Derechocivil = new materias("Derecho Civil", "DRCHC", 5, 4);
    materias Derechopenal = new materias("Derecho Penal", "DRCHP", 4, 5);
    materias Historia = new materias("Historia", "HIST", 4, 6);

    materias Quimica = new materias("Quimica", "QMC", 3, 7);
    materias Analogia = new materias("Analogia", "ANLG", 5, 8);
    materias Kinesiologia = new materias("Kinesiologia", "KNGA", 5, 9);

    materias Psicologiasocial = new materias("Psicologia Social", "PSGIAS", 4, 10);
    materias Psicologiaevolutiva = new materias("Psicologia Evolutiva", "PSGIAE", 4, 11);
    materias Psicopatologia = new materias("Psicopatologia", "PSPTGIA", 4, 12);

    List<materias> materiasProg = new ArrayList<>();

    materiasProg.add(programacion);
    materiasProg.add(ingles);
    materiasProg.add(matematicas);

    List<materias> materiasMed = new ArrayList<>();

    materiasMed.add(Quimica);
    materiasMed.add(Analogia);
    materiasMed.add(Kinesiologia);

    List<materias> materiasAbg = new ArrayList<>();
    materiasAbg.add(Derechocivil);
    materiasAbg.add(Derechopenal);
    materiasAbg.add(Historia);

    List<materias> materiasPsgia = new ArrayList<>();

    materiasPsgia.add(Psicologiaevolutiva);
    materiasPsgia.add(Psicologiasocial);
    materiasPsgia.add(Psicopatologia);

    carrera carreraprogamacion = new carrera("Programacion", 1, materiasProg, new ArrayList<>());
    carrera carreramedicina = new carrera("Medicina", 2, materiasMed, new ArrayList<>());
    carrera carrerapsicologia = new carrera("Psicologia", 3, materiasPsgia, new ArrayList<>());
    carrera carreraabogacia = new carrera("Abogacia", 4, materiasAbg, new ArrayList<>());

    List<carrera> carreras = new ArrayList<>();

    carreras.add(carreraprogamacion);
    carreras.add(carreramedicina);
    carreras.add(carrerapsicologia);
    carreras.add(carreraabogacia);

    Scanner sc = new Scanner(System.in);

    List<estudiante> estudiantes = new ArrayList<>();
    int opcion;
    do {

      System.out.println("//--UNVIME--\\");
      System.out.println("1.Agregar un estudiante");
      System.out.println("2.Listar materias");
      System.out.println("3.Listar estudiantes");
      System.out.println("4.Listar carreras ");
      System.out.println("5.Buscar un Estudiante");
      System.out.println("0.Salir del Programa");
      System.out.println("Seleccione una opcion a continuacion");
      opcion = sc.nextInt();

      switch (opcion) {
        case 1:
          sc.nextLine();
          System.out.println("Agrega los datos del estudiante");
          System.out.println("Nombre >");
          String nombre = sc.nextLine();

          System.out.println("Apellido >");
          String apellido = sc.nextLine();

          System.out.println("Edad > ");
          int edad = sc.nextInt();

          System.out.println("Ingrese el promedio");
          float promedio = sc.nextFloat();
          
          System.out.println("seleccione una carrera");

          for (carrera l : carreras){
             System.out.println(l.getid() + ". " + l.getnombre());
          }

          System.out.println("seleccione que carrera desea cursar por Id");

          int carrId = sc.nextInt();
          carrera carreraSeleccionada = null;

          for (carrera c : carreras) {
            if (c.getid() == carrId) {
              carreraSeleccionada = c;
              break;

            }

          }
          if (carreraSeleccionada != null) {
            List<carrera> carreraDelEstudiante = new ArrayList<>();
            carreraDelEstudiante.add(carreraSeleccionada);

            estudiante nuevo = new estudiante(nombre, apellido, edad, promedio, carreraDelEstudiante);

            estudiantes.add(nuevo); // Agrega al listado general
            carreraSeleccionada.getestudiate().add(nuevo); // Agrega a la carrera

            System.out.println("Estudiante agregado correctamente a " + carreraSeleccionada.getnombre());
          } else {
            System.out.println("Carrera no encontrada.");
          }

          break;
        case 2:

          System.out.println("--Seleccione una carrera para ver sus materias--");
          for (carrera c : carreras) {
            System.out.println(c.getid() + ". " + c.getnombre());
          }

          System.out.print("Ingrese el ID de la carrera: ");
          int idCarrera = sc.nextInt();

          carrera vermateriascarrera = null;
          for (carrera c : carreras) {
            if (c.getid() == idCarrera) {
              vermateriascarrera = c;
              break;
            }
          }

          if (vermateriascarrera != null) {
            System.out.println("Materias de la carrera " + vermateriascarrera.getnombre() + ":");
            for (materias m : vermateriascarrera.getmaterias()) {
              System.out.println("- " + m.getnombre() + " (" + m.getcodigo() + "), Créditos: " + m.getcredito());
            }

          } else {
            System.out.println("Carrera no encontrada.");
          }
          break;

        case 3:
          if (estudiantes.isEmpty()) {
            System.out.println("No hay estudiantes cargados");
          } else {
            System.out.println("--Listado de Estudiantes--");
            for (estudiante e : estudiantes) {
             System.out.println("Nombre: " + e.getnombre());
            System.out.println("Apellido: " + e.getapellido());
            System.out.println("Edad: " + e.getedad());
            System.out.println("Promedio: " + e.getpromedio());
            System.out.println("Cursa:" + e.getcarrera().get(0).getnombre());
            System.out.println("------------------------------");
            }
          }

          break;

        case 4: 
            System.out.println("--Listado de Carreras--");
            for (carrera c : carreras) {
              System.out.println(c.getid() + ". " + c.getnombre());
            }
            
          
          break;

        case 5:
        sc.nextLine(); //limpiar buffer
          System.out.println("ingrese el nombre del estudiante que desea buscar >");
          String nombreBuscado = sc.nextLine();
       
     boolean encontrado = false;
           for (estudiante e : estudiantes) { 
        if (e.getnombre().equalsIgnoreCase(nombreBuscado)) {
            System.out.println("Estudiante encontrado:");
            System.out.println("Nombre: " + e.getnombre());
            System.out.println("Apellido: " + e.getapellido());
            System.out.println("Edad: " + e.getedad());
            System.out.println("Promedio: " + e.getpromedio());
            System.out.println("Cursa:" + e.getcarrera().get(0).getnombre());
          
           encontrado = true;
            break;
              }
            
    if (!encontrado) {
        System.out.println("Estudiante no encontrado.");
    }
  }
    break;
        

          
        case 0:
          System.out.println("Saliendo del programa");
          break;

        default:

          System.out.println("ingreso una opcion invalida ingrese de nuevo");
          break;
      }

    } while (opcion != 0);

  }
}
