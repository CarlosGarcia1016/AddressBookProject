import java.util.Scanner;

public class Main2 {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        AddressBook addressBook = new AddressBook();

        int option;

        do {

            System.out.println("\n===== AGENDA TELEFÓNICA =====");
            System.out.println("1. Mostrar contactos");
            System.out.println("2. Agregar contacto");
            System.out.println("3. Eliminar contacto");
            System.out.println("4. Guardar contactos");
            System.out.println("5. Salir");
            System.out.print("Selecciona una opción: ");

            option = scanner.nextInt();
            scanner.nextLine();

            switch (option) {

                case 1:
                    addressBook.list();
                    break;

                case 2:

                    System.out.print("Ingresa número telefónico: ");
                    String number = scanner.nextLine();

                    System.out.print("Ingresa nombre: ");
                    String name = scanner.nextLine();

                    addressBook.create(number, name);
                    break;

                case 3:

                    System.out.print("Ingresa número a eliminar: ");
                    String deleteNumber = scanner.nextLine();

                    addressBook.delete(deleteNumber);
                    break;

                case 4:
                    addressBook.save();
                    break;

                case 5:
                    addressBook.save();
                    System.out.println("Saliendo del programa...");
                    break;

                default:
                    System.out.println("Opción inválida.");
            }

        } while (option != 5);

        scanner.close();
    }
}
