import java.util.List;

public class estudiante {

    private String nombre;
    private String apellido;
    private int edad;
    private float promedio;
    private List<carrera> carreras;


    public String getnombre() {
        return this.nombre;
    }

    public String setnombre(String nombre) {
        this.nombre = nombre;
        return this.nombre;
    }

    public String getapellido() {

        return this.apellido;
    }

    public String setapellido(String apellido) {
        this.apellido = apellido;
        return this.apellido;
    }

    public int getedad() {
        return this.edad;
    }

    public int setedad(int edad) {
        this.edad = edad;
        if(edad>16){
         System.out.println("invalido");
        }
      return this.edad;
    }

 
    

    public float getpromedio() {
        return this.promedio;
    }

    public float setpromedio(float promedio) {
        this.promedio = promedio;
        if((promedio < 0) ||(promedio > 10)){
            System.out.println("promedio invalido");
        }

        return this.promedio;

    }

       public List<carrera> getcarrera(){

         return carreras;
    }
    public void setcarrera(List<carrera> carreras){

        this.carreras = carreras;
    }

    public estudiante(String nombre, String apellido, int edad, float promedio,List<carrera>carreras) {

        this.nombre = nombre;
        this.apellido = apellido;
        this.edad = edad;
        this.promedio = promedio;
        this.carreras = carreras;
    }

   

}