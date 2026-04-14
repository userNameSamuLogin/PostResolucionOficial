

package ar.com.pimpinela.principal;
import java.util.Scanner;
import ar.com.pimpinela.model.*;
import ar.com.pimpinela.service.*;


public class Main {

    public static void main(String[] args) {

        CuentaService service = new CuentaServiceImp();
        Scanner scanner = new Scanner(System.in);
        int opcion;

        do {
            System.out.println("----------------");
            System.out.println("1. Agregar cuenta: ");
            System.out.println("2. Obtener cuenta: ");
            System.out.println("3. Eliminar cuenta: ");
            System.out.println("4. Mostrar cuentas: ");
            System.out.println("5. Cargar datos desde TXT: ");
            System.out.println("6. Depositar: ");
            System.out.println("7. Salir: ");
            opcion = scanner.nextInt();
            scanner.nextLine();

            switch (opcion) {
                case 1:
                    System.out.println("Titular: ");
                    String titular = scanner.nextLine();

                    System.out.println("Numero de cuenta: ");
                    int numero = scanner.nextInt();

                    System.out.println("saldo: ");
                    double saldo = scanner.nextDouble();

                    System.out.println("descubierto: ");
                    double descubierto = scanner.nextDouble();

                    CuentaCorriente nueva = new CuentaCorriente(titular, numero, saldo, descubierto);
                    service.agregarCuenta(nueva);
                    System.out.println("Cuenta agregada correctamente.");
                    
                    break;
                case 2:
                    System.out.println("Numero de cuenta: ");
                    int num = scanner.nextInt();

                    CuentaCorriente encontrar = service.buscarCuenta(num);

                    if (encontrar != null) {
                        System.out.println(encontrar);
                    } else {
                        System.out.println("Cuenta NO encontrada.");
                    }
                    break;
                
                    case 3:
                    System.out.println("Ingresar cuenta: ");
                    int nume = scanner.nextInt();
                    
                    if (service.eliminarCuenta(nume)) {
                        System.out.println("Cuenta eliminada.");
                    } else {
                        System.out.println("Cuenta NO encontrada.");
                    }
                    break;
                
                case 4:
                    System.out.println("-----CUENTAS-----");
                    for (CuentaCorriente a: service.obtenerTodas()) {
                        System.out.println(a);
                    }
                    break;
                case 5:
                    System.out.println("CARGANDO DATOS....");
                    service.cargarDesdeRepositorio();
                    break;

                case 6:
                    System.out.println("Ingrese la cuenta: ");
                    int n4 = scanner.nextInt();

                    CuentaCorriente e = service.buscarCuenta(n4);

                    if (e != null) {
                        System.out.println("Ingrese el monto a depositar: ");
                        double monto = scanner.nextDouble();

                        e.depositar(monto);
                        System.out.println("-----------");
                    } else  {
                        System.out.println("El valor ingresado NO puede ser depositado.");
                    }
                    break;
                
                case 7:
                    System.out.println("Saliendo del sistema bancario...");
                    break;
            
                default:
                    System.out.println("Opcion NO valida.");
                    break;
            }
        
        } while (opcion != 7);
        scanner.close();
        
    }
}