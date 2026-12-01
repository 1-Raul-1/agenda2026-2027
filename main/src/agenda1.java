import java.lang.ref.Cleaner;
import java.util.Locale;
import java.util.Scanner;

public class agenda1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        sc.useLocale(Locale.ENGLISH);

        int idactual = 0;
        int[] id = new int[99];
        String[] nombre = new String[99];
        int contador=0;
        int contador2=0;

        while (true) {
            System.out.println("Bienvenido a la agenda de contacto, porfavor escoge una opcion:");
            System.out.println("  1. Crear un nuevo contacto.");
            System.out.println("  2. Buscar un contacto.");
            System.out.println("  3. Modificar un contacto.");
            System.out.println("  4. Eliminar un contacto.");
            System.out.println("  5. Salir.");

            int opcion = sc.nextInt();

            if  (opcion == 1) {
                sc.nextLine();
                while(true) {
                    if(contador==2){
                        System.out.println("El nombre no puede estar vacio, saliendo al menu.");
                        break;
                    }
                    System.out.println("Nombre del nuevo contacto: ");
                    String pe = sc.nextLine().trim();
                    if (pe.equals("")) {
                        System.out.println("El nombre no puede estar vacio: ");
                        contador++;
                    } else {
                        nombre[idactual]=pe;
                        id[idactual]=idactual;
                        idactual=idactual+1;
                        System.out.println("El contacto se ha creado con el id " + idactual + " y con el nombre " + pe + ".");
                        break;
                    }
                }
                contador=0;
            } else if (opcion == 2) {
                while(true){
                    System.out.println("Pulsa 1 si quieres ver un contacto en concreto, pulse 2 si quiere que salgan todos los contactos: ");
                    String pil = sc.next().trim();
                    if (pil.equals("1")){
                        System.out.println("Dime el ID del usuario que quieres: ");
                        int pil2 = sc.nextInt();
                        if (pil2<=idactual){
                            System.out.println(nombre[pil2-1]);
                            break;
                        } else {
                            System.out.println("Lo siento el usuario no existe o ha sido eliminado.");
                            break;
                        }
                    } else if (pil.equals("2")){
                        while(contador2<idactual){
                            System.out.print(id[contador2]+1 + " ");
                            System.out.println(nombre[contador2]);
                            contador2++;
                        }
                        contador2=0;
                        break;
                    } else {
                        System.out.println("El numero que has puesto no es ni 1 ni 2, porfavor pon el numero bien.");
                        contador++;
                    }
                    if (contador==2){
                        System.out.println("Lo siento el numero que has puesto no es ni 1 ni 2, saliendo al menu.");
                        break;
                    }
                }
                contador=0;
            } else if (opcion == 3) {
                System.out.println("Has escogido la opcion de modificar un contacto, escoje el ID de el usuario a modificar.");
                String pil = sc.next().trim();
                if (pil.equals("")){
                    System.out.println("El id no puede estar vacio");
                }
                int pe = Integer.parseInt(pil);
                if (pe<=idactual){
                    System.out.println("El usuario existe, actualmente se llama " + nombre[pe-1] + " que nombre quieres que tenga:");
                    pil = sc.nextLine().trim();
                    while(pil!=""){
                    if (pil.equals("")) {
                        System.out.println("El nombre no puede estar vacio: ");
                    }
                    pil = sc.nextLine().trim();
                    }
                    System.out.println("El nuevo nombre del contacto es " + pil + ".");
                    nombre[pe] = pil;
                }
            } else if (opcion == 4) {
                System.out.println("Has escogido la opcion de eliminar un contacto, escoje el ID de el usuario a eliminar.");
                String pil = sc.next().trim();
                if (pil.equals("")){
                    System.out.println("El id no puede estar vacio");
                }
                int pe = Integer.parseInt(pil);
                if (pe<=idactual){
                    System.out.println("El usuario existe, actualmente se llama " + nombre[pe] + ", seguro que quieres eliminarlo, 1 si, cualquier otra cosa no.");
                    pil = sc.nextLine().trim();
                    if (!pil.equals("1")){
                        System.out.println("El usuario no se ha borrado.");
                    } else if (pil.equals("1")){
                        System.out.println("El usuario ha sido eliminado");
                        nombre[pe]=" ";
                    }
                }
            }  else if (opcion == 5) {
                System.out.println("Salir");
                return;
            }
        }
    }
}