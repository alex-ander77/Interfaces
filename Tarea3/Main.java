package Tarea3;
import java.util.Scanner;
public class Main {
    public static void main(String[]args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Ingrese el usuario: ");
        String usuario = sc.nextLine();
        System.out.println("Ingrese la clave: ");
        String clave = sc.nextLine();

        System.out.println("Ingrese el rol que desea ser: ");
        System.out.println("1. Administrador");
        System.out.println("2. Supervisor");
        System.out.println("3. Cajero");
        String opcion = sc.nextLine();

        if (opcion.equals("1")){
            Administrador a1 = new Administrador();
            if(a1.iniciarSesion(usuario,clave)){
                a1.gestionarDatos();
                a1.generarReporte();
            }

        } else if (opcion.equals("2")) {
            Supervisor s1 = new Supervisor();
            if(s1.iniciarSesion(usuario, clave)){
                s1.generarReporte();
            }
        } else if (opcion.equals("3")) {
            Cajero c1 = new Cajero();
            if(c1.iniciarSesion(usuario,clave)){
                c1.gestionarDatos();
            }
        } else {
            System.out.println("Opcion invalida");
        }


    }
}
