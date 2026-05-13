package Tarea3;

public class Cajero implements Autenticable, Gestionable{

    @Override
    public boolean iniciarSesion(String usuario, String clave) {
        if (usuario.equals("usuario") && clave.equals("1234")){
            return true;
        } else {
            System.out.println("usuario/clave incorrectos");
            return false;
        }
    }
    @Override
    public void gestionarDatos(){
        System.out.println("Gestionaras Datos de Caja 2026");
    }
}
