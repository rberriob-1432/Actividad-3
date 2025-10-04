
import com.mycompany.vehiculo.Vehiculo;
public class Main extends Vehiculo { 
    public Main(String marca) {
        super(marca);
    }
    public static void main(String[] args) {
        Vehiculo c1= new Coche("Audi");
        Vehiculo b1 =new Bicicleta("Bw");
        c1.Mover();
        b1.Mover();
    }
}
