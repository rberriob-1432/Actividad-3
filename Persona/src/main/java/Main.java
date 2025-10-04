
import com.mycompany.persona.Persona;

public class Main extends Persona {
 public static void main(String[] args) {
  Persona p1= new Persona("Pepe");
  Estudiante e1 = new Estudiante("Raul");
  Profesor pr1=new Profesor("Carlos");
  p1.Presentarse();
  e1.Presentarse();
  pr1.Presentarse();
}

    public Main(String nombre) {
        super(nombre);
    }
}
