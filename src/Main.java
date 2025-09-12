import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        Cuenta cta1 = new Cuenta();
        Cuenta cta2 = new Cuenta();
        Cuenta cta3 = new Cuenta();

        System.out.println("Ingrese datos para cuenta 1:");
        System.out.print("Numero de cuenta: ");
        cta1.setNumeroCuenta(sc.next());
        System.out.print("Dni del cliente: ");
        cta1.setDniCliente(sc.next());
        System.out.print("Saldo del cliente: ");
        cta1.setSaldo(sc.nextDouble());

        System.out.println("Ingrese datos para cuenta 2:");
        System.out.print("Numero de cuenta: ");
        cta2.setNumeroCuenta(sc.next());
        System.out.print("Dni del cliente: ");
        cta2.setDniCliente(sc.next());
        System.out.print("Saldo del cliente: ");
        cta2.setSaldo(sc.nextDouble());

        boolean salir = false;

        while (!salir) {
            System.out.println("\nSeleccione cuenta a operar:");
            System.out.println("1. Cuenta 1");
            System.out.println("2. Cuenta 2");
            System.out.println("3. Cuenta 3 (Crear nueva cuenta)");
            System.out.println("4. Salir");
            System.out.print("Opcion: ");

            int opcionCuenta = 0;

            if (sc.hasNextInt()) {
                opcionCuenta = sc.nextInt();
            } else {
                System.out.println("Debe ingresar un número.");
                sc.next(); // limpiar entrada inválida
                continue;
            }

            Cuenta cuentaSeleccionada = null;

            switch (opcionCuenta) {
                case 1:
                    cuentaSeleccionada = cta1;
                    break;
                case 2:
                    cuentaSeleccionada = cta2;
                    break;
                case 3:
                    System.out.println("Ingrese datos para cuenta 3:");
                    System.out.print("Numero de cuenta: ");
                    cta3.setNumeroCuenta(sc.next());
                    System.out.print("Dni del cliente: ");
                    cta3.setDniCliente(sc.next());
                    System.out.print("Saldo del cliente: ");
                    cta3.setSaldo(sc.nextDouble());
                    cuentaSeleccionada = cta3;
                    break;
                case 4:
                    salir = true;
                    continue;
                default:
                    System.out.println("Opcion no valida");
                    continue;
            }

            boolean backCuenta = false;

            while (!backCuenta) {
                System.out.println("\nMenu cuenta:");
                System.out.println("1. Ingresar dinero");
                System.out.println("2. Retirar dinero");
                System.out.println("3. Extraer dinero (20%)");
                System.out.println("4. Consultar saldo");
                System.out.println("5. Mostrar datos");
                System.out.println("6. Volver al menu principal");
                System.out.print("Opcion: ");

                int opCuenta = 0;

                if (sc.hasNextInt()) {
                    opCuenta = sc.nextInt();
                } else {
                    System.out.println("Debe ingresar un número.");
                    sc.next();
                    continue;
                }

                switch (opCuenta) {
                    case 1:
                    System.out.print("Cantidad a ingresar: ");
                    double ingreso = sc.nextDouble();
                    System.out.println("Nuevo saldo: " + cuentaSeleccionada.ingresar((int) ingreso));
                    break;

                    case 2:
                        System.out.print("Cantidad a retirar: ");
                        double retiro = sc.nextDouble();
                        System.out.println("Nuevo saldo: " + cuentaSeleccionada.retirar((int) retiro));
                        break;
                    case 3:
                        System.out.println("Nuevo saldo: " + cuentaSeleccionada.extraer());
                        break;
                    case 4:
                        System.out.println("Saldo actual: " + cuentaSeleccionada.saldo());
                        break;
                    case 6:
                        backCuenta = true;
                        break;
                    default:
                        System.out.println("Opcion no valida");

                }
            }
        }

    }
}





