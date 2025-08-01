import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        WordToNumber convertor = new PalabrasANumeros();
        int num = 0;
        boolean fin = false;
        do{
            System.out.println("Ingrese el numero en formato escrito");
            String n = s.nextLine();
            num = convertor.ToNumber(n);
            fin = n.equals("fin");
            System.out.println("el numero es: " + num);
        }while (!fin);
    }

}
