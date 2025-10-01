import java.util.List;
import java.util.ArrayList;



public class universidad {
    private String nombre;
    private String direccion;
    private List<estudiante> estudiantes;
    private List<carrera> carreras;

    public List<carrera> getcarreras(){

      return carreras;
    }
   public void setcarrera(List<carrera> carreras){

      this.carreras = carreras;
   }

    public List<estudiante> getestudiante(){

        return estudiantes;
    }

    
    public void setestudiante(List<estudiante> estudiantes){

        this.estudiantes = estudiantes;
    }

public String getnombre(){
    return this.nombre;
}
public String setnombre(String nombre){

     this.nombre = nombre;
     return this.nombre;
}

public String getdireccion(){

   return this.direccion;
}

public String setdireccion(String direccion){

    this.direccion = direccion;
    return this.direccion;
}  

   public universidad(String nombre,String direccion,List<estudiante>estudiantes,List<carrera>carreras){

    this.nombre = nombre;
    this.direccion = direccion;
    this.estudiantes = estudiantes;
    this.carreras = carreras;
 }

 


}
