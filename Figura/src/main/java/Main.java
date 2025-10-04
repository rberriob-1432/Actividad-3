
import com.mycompany.figura.Figura;
public class Main extends Figura{
    
   public static void main(String[] args){
       Circulo c1=new Circulo(3.453);
       Rectangulo r1=new Rectangulo(4.34,2.342);
       r1.mostrarResultados();
       c1.mostrarResultados();
   }
}
