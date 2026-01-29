import java.util.Scanner;

public class Principal {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int opcion=0;

        while(opcion!=3){
            System.out.println("----Luigi´s Pizza----");
            System.out.println("1. Pedir Pizza");
            System.out.println("2. Ver total de la Caja");
            System.out.println("3. Salir");
            System.out.println("Elija una opción: ");
            opcion = sc.nextInt();
            sc.nextLine();

            switch(opcion){
                case 1:
                    System.out.println("Nombre de la Pizza: ");
                    String nombre=sc.nextLine();

                    System.out.println("¿Es familiar? (true/false)");
                    boolean esFamiliar=sc.nextBoolean();

                    System.out.println("Numero de ingredientes extra: ");
                    int numIngredientes=sc.nextInt();

                    Pizza pizza= new Pizza(nombre, esFamiliar, numIngredientes);
                    System.out.println(pizza);
                    pizza.servir();
                    break;

                    case 2:
                        System.out.println("El total de la caja es: "+Pizza.getTotalCaja()+"€");
                        break;

                        case 3:
                            System.out.println("Saliendo del sistema.....");
                            break;

                            default:
                                System.out.println("Opción no valida.");
            }
        }
        sc.close();
    }
}
