import java.util.List;
import java.util.Scanner;

/**
 * Main
 * Vista de consola. ÚNICA clase que imprime y lee del usuario.
 */
public class Main {
    public static void main(String[] args) {
        ControladorCooperativa ctrl = new ControladorCooperativa();
        ctrl.inicializarCatalogo();

        Scanner sc = new Scanner(System.in);
        int op;

        do {
            System.out.println("\n=== SISTEMA DISPOSITIVOS AGRÍCOLAS ===");
            System.out.println("1) Listar equipos");
            System.out.println("2) Buscar por ID");
            System.out.println("3) Buscar por nombre");
            System.out.println("4) Ordenar por consumo");
            System.out.println("5) Medir (si es Medible)");
            System.out.println("6) Ejecutar acción (si es Accionable)");
            System.out.println("7) Registrar evento (si es Registrable)");
            System.out.println("0) Salir");
            System.out.print("Opción: ");
            op = leerEntero(sc);

            switch (op) {
                case 1: {
                    List<String> lista = ctrl.listarEquipos();
                    if (lista.isEmpty()) System.out.println("No hay equipos.");
                    for (String s : lista) System.out.println(s);
                    break;
                }
                case 2: {
                    System.out.print("ID: ");
                    int id = leerEntero(sc);
                    var d = ctrl.buscarPorId(id);
                    System.out.println(d != null ? d.toString() : "No encontrado.");
                    break;
                }
                case 3: {
                    System.out.print("Nombre exacto: ");
                    String nombre = sc.nextLine();
                    var d = ctrl.buscarPorNombre(nombre);
                    System.out.println(d != null ? d.toString() : "No encontrado.");
                    break;
                }
                case 4: {
                    List<String> orden = ctrl.ordenarPorConsumo();
                    for (String s : orden) System.out.println(s);
                    break;
                }
                case 5: {
                    System.out.print("ID: ");
                    int id = leerEntero(sc);
                    System.out.println(ctrl.medir(id));
                    break;
                }
                case 6: {
                    System.out.print("ID: ");
                    int id = leerEntero(sc);
                    System.out.println(ctrl.ejecutarAccion(id));
                    break;
                }
                case 7: {
                    System.out.print("ID: ");
                    int id = leerEntero(sc);
                    System.out.print("Evento: ");
                    String ev = sc.nextLine();
                    System.out.println(ctrl.registrarEvento(id, ev));
                    break;
                }
                case 0:
                    System.out.println("Saliendo...");
                    break;
                default:
                    System.out.println("Opción inválida.");
            }

        } while (op != 0);

        sc.close();
    }

    private static int leerEntero(Scanner sc) {
        while (!sc.hasNextInt()) {
            System.out.print("Ingrese un número: ");
            sc.next();
        }
        int v = sc.nextInt();
        sc.nextLine(); // limpia buffer
        return v;
    }
}

