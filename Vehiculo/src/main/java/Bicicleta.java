import com.mycompany.vehiculo.Vehiculo;
public class Bicicleta extends Vehiculo {
    public Bicicleta(String marca){
        super(marca);
    }
    @Override
     public String Mover(){
         System.out.println("Me estoy moviendo soy una bicicleta y mi marca es "+getMarca());
        return null;
     }
}
