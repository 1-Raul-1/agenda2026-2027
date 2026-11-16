import java.lang.ref.Cleaner;
import java.util.Locale;
import java.util.Scanner;

public class agenda1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        sc.useLocale(Locale.ENGLISH);
        while (true) {
            System.out.println("Bienvenido a la agenda de contacto, porfavor escoge una opcion:");
            System.out.println("  1. Crear un nuevo contacto.");
            System.out.println("  2. Buscar un contacto.");
            System.out.println("  3. Modificar un contacto.");
            System.out.println("  4. Eliminar un contacto.");
            System.out.println("  5. Salir.");

            int opcion = sc.nextInt();

            if  (opcion == 1) {
                System.out.println("Crear un nuevo contacto");
            } else if (opcion == 2) {
                System.out.println("Buscar un contacto");
            } else if (opcion == 3) {
                System.out.println("Modificar un contacto");
            } else if (opcion == 4) {
                System.out.println("Eliminar un contacto");
            }  else if (opcion == 5) {
                System.out.println("Salir");
                return;
            }
        }
    }
}