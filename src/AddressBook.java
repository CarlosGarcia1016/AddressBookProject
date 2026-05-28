import java.io.*;
import java.util.HashMap;
import java.util.Map;

public class AddressBook {

    private HashMap<String, String> contacts;
    private final String FILE_NAME = "contacts.csv";

    public AddressBook() {
        contacts = new HashMap<>();
        load();
    }

    // Cargar contactos desde archivo
    public void load() {
        try (BufferedReader br = new BufferedReader(new FileReader(FILE_NAME))) {

            String line;

            while ((line = br.readLine()) != null) {
                String[] data = line.split(",");

                if (data.length == 2) {
                    contacts.put(data[0], data[1]);
                }
            }

        } catch (IOException e) {
            System.out.println("No existe archivo de contactos, se creará uno nuevo.");
        }
    }

    // Guardar contactos en archivo
    public void save() {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(FILE_NAME))) {

            for (Map.Entry<String, String> entry : contacts.entrySet()) {
                bw.write(entry.getKey() + "," + entry.getValue());
                bw.newLine();
            }

            System.out.println("Contactos guardados correctamente.");

        } catch (IOException e) {
            System.out.println("Error al guardar contactos.");
        }
    }

    // Mostrar contactos
    public void list() {

        System.out.println("\nContactos:");

        if (contacts.isEmpty()) {
            System.out.println("La agenda está vacía.");
        } else {

            for (Map.Entry<String, String> entry : contacts.entrySet()) {
                System.out.println(entry.getKey() + " : " + entry.getValue());
            }
        }
    }

    // Crear contacto
    public void create(String number, String name) {

        if (contacts.containsKey(number)) {
            System.out.println("El número ya existe.");
        } else {
            contacts.put(number, name);
            System.out.println("Contacto agregado correctamente.");
        }
    }

    // Eliminar contacto
    public void delete(String number) {

        if (contacts.containsKey(number)) {
            contacts.remove(number);
            System.out.println("Contacto eliminado.");
        } else {
            System.out.println("Contacto no encontrado.");
        }
    }
}

