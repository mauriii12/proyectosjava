
public class materias {
   private  String nombre;
   private  String codigo;
   private  int credito;
   private  int id;
 

public String getnombre(){

    return this.nombre;
}
public String setnombre(String nombre){
    this.nombre = nombre;
    return this.nombre;
}

 public String getcodigo(){
    return this.codigo;
 }
public String setcodigo(String codigo){
    this.codigo = codigo;
    return this.codigo;
}
public int getcredito(){
    return  this.credito;
}
public int setcredito(int credito){
    this.credito = credito;
    return this.credito;
}
public int getid(){
    return this.id;
}

public int setid(int id){
    this.id = id;
    return this.id;
}

public materias(String nombre,String codigo,int credito,int id){

    this.nombre = nombre;
    this.codigo = codigo;
    this.credito = credito;
    this.id = id;

}
public String toString() {

    return "materia [nombre =" + nombre +",codigo =" + codigo + 
     ",credito =" + credito + ",id=" + id + "]" ;
}

}
