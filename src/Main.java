import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);



        Cuenta cta1= new Cuenta();
        System.out.println("Ingrese numero de cuenta:");
        cta1.setNumeroCuenta(sc.next());
        System.out.println("Ingrese Dni del cliente:");
        cta1.setDniCliente(sc.next());
        System.out.println("Ingrese Saldo del cliente:");
        cta1.setSaldo(sc.nextDouble());

        Cuenta cta2= new Cuenta();
        System.out.println("Ingrese numero de cuenta:");
        cta2.setNumeroCuenta(sc.next());
        System.out.println("Ingrese Dni del cliente:");
        cta2.setDniCliente(sc.next());
        System.out.println("Ingrese Saldo del cliente:");
        cta2.setSaldo(sc.nextDouble());

        Cuenta cta3= new Cuenta();
        System.out.println("Ingrese numero de cuenta:");
        cta3.setNumeroCuenta(sc.next());
        System.out.println("Ingrese Dni del cliente:");
        cta3.setDniCliente(sc.next());
        System.out.println("Ingrese Saldo del cliente:");
        cta3.setSaldo(sc.nextDouble());


        System.out.println("Nuevo Saldo del cliente:");
        System.out.println( cta1.ingresar(828000));
        System.out.println(cta1.datos());

        System.out.println("Nuevo Saldo del cliente:");
        System.out.println( cta1.retirar(828000));
        System.out.println(cta1.datos());

        System.out.println("Nuevo Saldo del cliente:");
        System.out.println( cta1.extraer(828000));
        System.out.println(cta1.datos());

        System.out.println("Nuevo Saldo del cliente:");
        System.out.println( cta1.saldo(828000));
        System.out.println(cta1.datos());

//Cta 2:
        System.out.println("Nuevo Saldo del cliente:");
        System.out.println( cta2.ingresar(955200));
        System.out.println(cta2.datos());

        System.out.println("Nuevo Saldo del cliente:");
        System.out.println( cta2.retirar(955200));
        System.out.println(cta2.datos());

        System.out.println("Nuevo Saldo del cliente:");
        System.out.println( cta2.extraer(955200));
        System.out.println(cta2.datos());

        System.out.println("Nuevo Saldo del cliente:");
        System.out.println( cta2.saldo(955200));
        System.out.println(cta2.datos());

//Cta 3:
        System.out.println("Nuevo Saldo del cliente:");
        System.out.println( cta3.ingresar(100150));
        System.out.println(cta3.datos());

        System.out.println("Nuevo Saldo del cliente:");
        System.out.println( cta3.retirar(100150));
        System.out.println(cta3.datos());

        System.out.println("Nuevo Saldo del cliente:");
        System.out.println( cta3.extraer(100150));
        System.out.println(cta3.datos());

        System.out.println("Nuevo Saldo del cliente:");
        System.out.println( cta3.saldo(100150));
        System.out.println(cta3.datos());



     // Crear Lista
        List<Cuenta> lstcuenta=new ArrayList<>();
        lstcuenta.add(cta1);
        lstcuenta.add(cta1);
        lstcuenta.add(cta1);
        System.out.println(lstcuenta.toString());

        for (Cuenta c:lstcuenta){
            System.out.println(c);
        }


    }

    }






