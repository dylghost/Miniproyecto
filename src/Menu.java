import java.util.Scanner;

public class Menu {

    private Refugio refugio;
    private Scanner scanner;

    public Menu() {
        refugio = new Refugio();
        scanner = new Scanner(System.in);
    }

    public void iniciar() {
        int opcion = 0;

        do {
            try {
                System.out.println("\n--- MENU ---");
                System.out.println("1. Registrar perro");
                System.out.println("2. Registrar gato");
                System.out.println("3. Mostrar animales");
                System.out.println("4. Buscar animal por id");
                System.out.println("5. Cambiar estado");
                System.out.println("6. Ejecutar accion");
                System.out.println("7. Salir");
                System.out.print("Opcion: ");

                opcion = scanner.nextInt();
                scanner.nextLine();

                switch (opcion) {

                    case 1:
                        registrarPerro();
                        break;

                    case 2:
                        registrarGato();
                        break;

                    case 3:
                        refugio.mostrarAnimales();
                        break;

                    case 4:
                        buscarAnimal();
                        break;

                    case 5:
                        cambiarEstado();
                        break;

                    case 6:
                        ejecutarAccion();
                        break;

                    case 7:
                        System.out.println("Saliendo...");
                        break;

                    default:
                        System.out.println("Opcion invalida");
                }

            } catch (Exception e) {
                System.out.println("Error: entrada invalida");
                scanner.nextLine();
            }

        } while (opcion != 7);
    }

    private void registrarPerro() {
        System.out.print("ID: ");
        String id = scanner.nextLine();

        System.out.print("Nombre: ");
        String nombre = scanner.nextLine();

        System.out.print("Edad: ");
        int edad = scanner.nextInt();
        scanner.nextLine();

        System.out.print("Estado: ");
        String estado = scanner.nextLine();

        refugio.registrarPerro(new Perro(id, nombre, edad, estado));
    }

    private void registrarGato() {
        System.out.print("ID: ");
        String id = scanner.nextLine();

        System.out.print("Nombre: ");
        String nombre = scanner.nextLine();

        System.out.print("Edad: ");
        int edad = scanner.nextInt();
        scanner.nextLine();

        System.out.print("Estado: ");
        String estado = scanner.nextLine();

        refugio.registrarGato(new Gato(id, nombre, edad, estado));
    }

    private void buscarAnimal() {
        System.out.print("ID: ");
        String id = scanner.nextLine();

        Animal a = refugio.buscarPorId(id);
        if (a != null) {
            System.out.println("Encontrado: " + a.getNombre());
        } else {
            System.out.println("No existe");
        }
    }

    private void cambiarEstado() {
        System.out.print("ID: ");
        String id = scanner.nextLine();

        System.out.print("Nuevo estado: ");
        String estado = scanner.nextLine();

        refugio.cambiarEstado(id, estado);
    }

    private void ejecutarAccion() {
        System.out.print("ID: ");
        String id = scanner.nextLine();

        Animal a = refugio.buscarPorId(id);
        if (a != null) {
            a.hacerSonido();
            a.mostrarAccion();
        } else {
            System.out.println("No existe");
        }
    }
}
