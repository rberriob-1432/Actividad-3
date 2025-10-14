
import com.mycompany.persona.Persona;

public abstract class Estudiante extends Persona {
    
    public Estudiante(String nombre) {
        super(nombre);
    }
    @Override
    public void Presentarse(){
    System.out.println("Hola soy un estudiante y mi nombre es "+getNombre());
}
}
