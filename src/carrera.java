import java.util.List;
import java.util.ArrayList;


public class carrera {
    private int id;
    private String nombre;
    private List<materias> materias;
    private List<estudiante> estudiantes;


public int getid(){

    return this.id;
}

public int setid(int id){

   this.id = id;
   return this.id;

}
public String getnombre(){

    return this.nombre;
}

public String setnombre(String nombre){

    this.nombre = nombre;
    return this.nombre;
}
   public List<materias> getmaterias() {
        return materias;
    }
    public void setmaterias(List<materias> materias) {
        this.materias = materias;
    }

    public List<estudiante> getestudiate(){

         return estudiantes;
    }
    public void setestudiante(List<estudiante> estudiante){

        this.estudiantes = estudiante;
    }

    public carrera(String nombre,int id,List<materias>materias,List<estudiante>estudiantes){

        this.nombre = nombre;
        this.id = id;
        this.materias = materias;
        this.estudiantes = estudiantes;
    }

    
}