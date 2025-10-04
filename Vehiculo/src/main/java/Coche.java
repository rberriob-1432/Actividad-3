import com.mycompany.vehiculo.Vehiculo;
public class Coche extends Vehiculo {
    
    public Coche(String marca) {
        super(marca);
    }
    @Override
     public String Mover(){
         System.out.println("Me estoy moviendo soy un coche y mi marca es "+getMarca());
        return null;
     }
}
