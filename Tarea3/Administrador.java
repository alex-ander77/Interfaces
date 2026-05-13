package Tarea3;

public class Administrador implements Autenticable, Reportable, Gestionable{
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
    public void generarReporte(){
        System.out.println("Gestionaras Reporte como Administrador 2026");
    }
    @Override
    public void gestionarDatos(){
        System.out.println("Gestionaras Datos como Administrador 2026");
    }
}
