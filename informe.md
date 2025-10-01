
*INFORME*

## Encapsulamiento
En las clases se usaron atributos privados y se accede a ellos solo a través de métodos `get` y `set`.  
Esto protege los datos y asegura que cualquier cambio pase por un método controlado.  

## Relaciones entre clases
Las clases están relacionadas usando listas:  
- Una carrera tiene varias materias y también estudiantes.  
- Un estudiante puede estar asociado a una o más carreras.  
- La universidad contiene la lista general de carreras y de estudiantes.  

De esta manera se representan las relaciones de muchos a muchos (estudiantes y carreras) y de uno a muchos (carreras y materias).  

## Validaciones
En algunos setters se agregaron validaciones para evitar datos inválidos:  
- La edad del estudiante muestra un mensaje si no es válida.  
- El promedio debe estar entre 0 y 10; si no, se marca como inválido.