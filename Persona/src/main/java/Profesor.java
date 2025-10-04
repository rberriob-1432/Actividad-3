
import com.mycompany.persona.Persona;


public class Profesor extends Persona {
    
    public Profesor(String nombre) {
        super(nombre);
    }
    @Override
    public void Presentarse(){
    System.out.println("Hola soy un Profeor y mi nombre es "+getNombre());
}
}
