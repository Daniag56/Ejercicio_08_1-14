
import java.util.Scanner;
import matematicas.Funciones;
public class App {

    public static void main(String[] args) throws Exception {
        try (Scanner sc = new Scanner(System.in)) {
            int num;
            //Ejercicio 1
            System.out.println("Introduzca un numero para saber si es capicua");
            num = sc.nextInt();
            boolean capicua = Funciones.esCapicua(num);
          
        }
    }
}
